# report/cleanup-old-reports.sh

#!/bin/bash

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

source "$SCRIPT_DIR/config.sh"

cd "$REPORT_ROOT"

echo "🧹 Cleanup old reports"

ls -dt */ \
  | grep -v latest \
  | tail -n +$((KEEP_REPORTS + 1)) \
  | xargs -r rm -rf

echo "✅ Cleanup completed"

