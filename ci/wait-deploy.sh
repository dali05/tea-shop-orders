#!/usr/bin/env bash
set -euo pipefail
# Waits for a run of the deployment project. Green there = green here. Red there = red here.
# Use: ci/wait-deploy.sh <number of the run>     Needs: GH_TOKEN, DEPLOY (owner/project).
run="$1"
address="https://github.com/$DEPLOY/actions/runs/$run"
echo "The deployment runs here: $address"
start=$SECONDS
while true; do
  state=$(gh api "repos/$DEPLOY/actions/runs/$run" --jq '.status + " " + (.conclusion // "-")')
  seconds=$((SECONDS - start))
  echo "$seconds s: $state"
  case "$state" in
    "completed success") exit 0 ;;
    completed*) echo "::error::The deployment is red (${state#completed }): $address"; exit 1 ;;
    queued*) if [ "$seconds" -ge 60 ] && [ -z "${said:-}" ]; then said=yes; echo "Still in the queue after 60 s: is the runner off?"; fi ;;
  esac
  [ "$seconds" -lt 300 ] || { echo "::error::No answer after 5 minutes: $address"; exit 1; }
  sleep 5
done
