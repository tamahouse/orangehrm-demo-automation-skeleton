#!/bin/bash

set -e

REPORT_ROOT=$1

if [ -z "$REPORT_ROOT" ]; then
  echo "❌ Missing REPORT_ROOT"
  exit 1
fi

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

TEMPLATE_FILE="$SCRIPT_DIR/index.template.html"

OUTPUT_FILE="$REPORT_ROOT/index.html"

REPORT_ITEMS_FILE=$(mktemp)

for TAG_PATH in $(ls -dt "$REPORT_ROOT"/*/ 2>/dev/null); do

  TAG=$(basename "$TAG_PATH")

  if [ "$TAG" = "latest" ]; then
    continue
  fi

  DATE_TIME=$(TZ=Asia/Bangkok date -r "$TAG_PATH" "+%Y-%m-%d %H:%M")

  {
    echo "<div class=\"report-card\">"

    echo "
      <div class=\"report-header\">
        <div class=\"report-title\">
          $TAG
        </div>

        <div class=\"report-date\">
          $DATE_TIME
        </div>
      </div>
    "

    echo "<div class=\"browser-list\">"

    for BROWSER_PATH in "$REPORT_ROOT/$TAG"/*; do

      if [ ! -d "$BROWSER_PATH" ]; then
        continue
      fi

      BROWSER=$(basename "$BROWSER_PATH")

      STATUS="Unknown"
      CLASS="unknown"

      SUMMARY_FILE="$BROWSER_PATH/widgets/summary.json"

      if [ -f "$SUMMARY_FILE" ]; then

        FAILED=$(jq '.statistic.failed' "$SUMMARY_FILE")
        BROKEN=$(jq '.statistic.broken' "$SUMMARY_FILE")

        if [ "$FAILED" -gt 0 ] || [ "$BROKEN" -gt 0 ]; then
          STATUS="❌ Failed"
          CLASS="failed"
        else
          STATUS="✅ Passed"
          CLASS="success"
        fi
      fi

      echo "
        <a class=\"browser-link $CLASS\"
           href=\"./$TAG/$BROWSER/index.html\">

           <span>$BROWSER</span>

           <span class=\"browser-status\">
             $STATUS
           </span>

        </a>
      "

    done

    echo "</div>"

    echo "</div>"

  } >> "$REPORT_ITEMS_FILE"

done

awk '
BEGIN {
  while ((getline line < "'"$REPORT_ITEMS_FILE"'") > 0)
    items = items line "\n"
}

/{{REPORT_ITEMS}}/ {
  sub(/{{REPORT_ITEMS}}/, items)
}

{ print }

' "$TEMPLATE_FILE" > "$OUTPUT_FILE"

rm -f "$REPORT_ITEMS_FILE"

echo "✅ index.html generated"