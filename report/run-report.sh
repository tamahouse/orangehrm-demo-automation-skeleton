# report/run-report.sh

#!/bin/bash

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

source "$SCRIPT_DIR/config.sh"

TAG=$1

if [ -z "$TAG" ]; then
  echo "❌ Missing TAG"
  echo "Usage: ./run-report.sh <tag>"
  exit 1
fi

RESULT_TEMP="$RESULT_ROOT/$TAG"

if [ ! -d "$RESULT_TEMP" ]; then
  echo "❌ Result folder not found"
  echo "$RESULT_TEMP"
  exit 1
fi

export PATH=$PATH:/opt/allure/bin

echo "📂 Browsers:"
ls -la "$RESULT_TEMP"

for BROWSER in $(ls "$RESULT_TEMP"); do

  RESULTS_BROWSER="$RESULT_TEMP/$BROWSER"
  REPORT_BROWSER="$REPORT_ROOT/$TAG/$BROWSER"

  if [ ! -d "$RESULTS_BROWSER" ]; then
    echo "⚠️ Skip $BROWSER (folder not found)"
    continue
  fi

  if [ -z "$(ls -A "$RESULTS_BROWSER")" ]; then
    echo "⚠️ Skip $BROWSER (empty)"
    continue
  fi

  echo "🚀 Generate report for $BROWSER"

  mkdir -p "$REPORT_BROWSER"

  "$ALLURE_BIN" generate \
    "$RESULTS_BROWSER" \
    -o "$REPORT_BROWSER" \
    --clean

done

echo "🔄 Update latest"

rm -rf "$REPORT_ROOT/latest"

ln -sfn \
  "$REPORT_ROOT/$TAG" \
  "$REPORT_ROOT/latest"

echo "🧱 Generate index"

chmod +x "$SCRIPT_DIR/generate-index.sh"

"$SCRIPT_DIR/generate-index.sh" "$REPORT_ROOT"

echo "🧹 Cleanup old reports"

chmod +x "$SCRIPT_DIR/cleanup-old-reports.sh"

"$SCRIPT_DIR/cleanup-old-reports.sh"

echo "✅ Report generation completed"
