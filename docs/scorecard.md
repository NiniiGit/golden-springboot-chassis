# Scorecard
This service is evaluated against the platform scorecard (Service Readiness v0.1.1).
See the centralized spec in the platform standards repository.

## Local test (private repo)
If the standards repo is private, pass a PAT with read access:

```bash
curl -H "Authorization: token <PAT>" -fsSL -o /tmp/scorecard.yaml \
  https://raw.githubusercontent.com/NiniiGit/platform-standards/v0.1.1/standards/scorecard.yaml
curl -H "Authorization: token <PAT>" -fsSL -o /tmp/scorecard_eval.py \
  https://raw.githubusercontent.com/NiniiGit/platform-standards/v0.1.1/scripts/scorecard_eval.py
python3 /tmp/scorecard_eval.py . --scorecard /tmp/scorecard.yaml --mode informational
```
