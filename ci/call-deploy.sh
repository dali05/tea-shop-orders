#!/usr/bin/env bash
set -euo pipefail
# Asks the deployment project to deploy, then waits for its answer.
# Use: ci/call-deploy.sh <staging|production> <commit> [other inputs, like broken=true]
# Needs: GH_TOKEN (the key of the deployment project), DEPLOY (owner/project), DEPLOY_REF (its branch).
target="$1"; commit="$2"; shift 2
inputs=(-f "target=$target" -f "commit=$commit" -f "run_id=$GITHUB_RUN_ID")
for more in "$@"; do inputs+=(-f "$more"); done

answer=$(gh workflow run deploy.yaml -R "$DEPLOY" --ref "$DEPLOY_REF" "${inputs[@]}" 2>&1) || { echo "$answer"; exit 1; }
echo "$answer"
run=$(grep -o 'actions/runs/[0-9]*' <<<"$answer" | head -1 | cut -d/ -f3 || true)
if [ -z "$run" ]; then
  echo "gh did not give the address of the run: I ask for the newest one"
  sleep 5
  run=$(gh api "repos/$DEPLOY/actions/workflows/deploy.yaml/runs?event=workflow_dispatch&per_page=1" --jq '.workflow_runs[0].id')
fi
exec "$(dirname "$0")/wait-deploy.sh" "$run"
