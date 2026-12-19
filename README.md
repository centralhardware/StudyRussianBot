# study-russian-bot

A Telegram bot for practising Russian spelling rules. The learner picks a rule from a menu, gets
words to fill in, and the bot tracks their progress per rule.

Commands: `/start` (reset the current test), `/rules` (choose a rule), `/profile` (progress),
`/menu`, `/help`.

## How it runs

Kotlin on [ktgbotapi](https://github.com/InsanusMokrassar/ktgbotapi) with
[ktgbotapi-commons](https://github.com/centralhardware/ktgbotapi-commons). Jib builds the image in
`.github/workflows/build.yml` and pushes it to `ghcr.io/centralhardware/study-russian-bot`.
Words, rules and progress live in PostgreSQL.

## Configuration

| Variable | Required | Meaning |
|---|---|---|
| `BOT_TOKEN` | yes | Bot API token |
| `POSTGRES_URL` | yes | JDBC URL of the database |
| `POSTGRES_USERNAME`, `POSTGRES_PASSWORD` | yes | Database credentials |
| `CLICKHOUSE_JDBC_URL` | no | Enables update logging to ClickHouse (ktgbotapi-commons) |
| `HEALTHCHECK_*` | no | Health-check endpoint settings (ktgbotapi-commons) |

## License

AGPL-3.0, see [LICENSE](LICENSE).
