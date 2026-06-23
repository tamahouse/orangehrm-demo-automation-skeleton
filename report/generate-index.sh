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

  # Cập nhật múi giờ chuẩn xác
  DATE_TIME=$(TZ=Asia/Ho_Chi_Minh date -r "$TAG_PATH" "+%d/%m/%Y %H:%M")

  {
    echo "<div class=\"report-card\">"
    echo "  <div class=\"report-header\">"
    echo "    <div class=\"report-title\">🚀 $TAG</div>"
    echo "    <div class=\"report-date\">🕒 $DATE_TIME</div>"
    echo "  </div>"
    echo "  <div class=\"browser-list\">"

    for BROWSER_PATH in "$REPORT_ROOT/$TAG"/*; do

      if [ ! -d "$BROWSER_PATH" ]; then
        continue
      fi

      BROWSER=$(basename "$BROWSER_PATH")
      SUMMARY_FILE="$BROWSER_PATH/widgets/summary.json"
      
      STATUS_CLASS="status-unknown"
      STATS_HTML="<span class=\"badge badge-total\">No Data</span>"

      if [ -f "$SUMMARY_FILE" ]; then
        # Parse thêm data từ Allure summary
        FAILED=$(jq -r '.statistic.failed // 0' "$SUMMARY_FILE")
        BROKEN=$(jq -r '.statistic.broken // 0' "$SUMMARY_FILE")
        PASSED=$(jq -r '.statistic.passed // 0' "$SUMMARY_FILE")
        TOTAL=$(jq -r '.statistic.total // 0' "$SUMMARY_FILE")
        
        TOTAL_FAILS=$((FAILED + BROKEN))

        if [ "$TOTAL_FAILS" -gt 0 ]; then
          STATUS_CLASS="status-failed"
        elif [ "$TOTAL" -gt 0 ] && [ "$TOTAL_FAILS" -eq 0 ]; then
          STATUS_CLASS="status-passed"
        fi

        # Khối HTML hiển thị metric rõ ràng
        STATS_HTML="
          <span class=\"badge badge-total\">Total: $TOTAL</span>
          <span class=\"badge badge-passed\">✔ $PASSED</span>
          <span class=\"badge badge-failed\">✘ $TOTAL_FAILS</span>
        "
      fi

      # Determine Icon based on string
      ICON="🌐"
      if [[ "${BROWSER,,}" == *"chrome"* ]]; then ICON="🔵"; fi
      if [[ "${BROWSER,,}" == *"firefox"* ]]; then ICON="🦊"; fi
      if [[ "${BROWSER,,}" == *"edge"* ]]; then ICON="🌊"; fi
      if [[ "${BROWSER,,}" == *"safari"* ]]; then ICON="🧭"; fi

      echo "    <a class=\"browser-link $STATUS_CLASS\" href=\"./$TAG/$BROWSER/index.html\">"
      echo "      <div class=\"browser-info\">"
      echo "        <span class=\"browser-icon\">$ICON</span>"
      echo "        <span class=\"browser-name\">$BROWSER</span>"
      echo "      </div>"
      echo "      <div class=\"stats-group\">"
      echo "        $STATS_HTML"
      echo "      </div>"
      echo "    </a>"

    done

    echo "  </div>"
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

echo "✅ index.html generated successfully with new UI layout"