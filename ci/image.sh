#!/usr/bin/env bash
set -euo pipefail
# Builds the image of ONE commit, from the jar that was tested.
# Use: ci/image.sh <commit>
# The name: IMAGE if it is set (GitLab, Jenkins), if not ghcr.io/<owner>/<project> in small letters.
commit="$1"
image="${IMAGE:-ghcr.io/${GITHUB_REPOSITORY,,}}"
docker build --build-arg "APP_COMMIT=$commit" -t "$image:$commit" .
echo "Built: $image:$commit"
