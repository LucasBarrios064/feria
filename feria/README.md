# Feria

## Local configuration

The application reads database, email, and Twilio credentials from environment
variables. Set the database variables in PowerShell before starting:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/Feria?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Argentina/Buenos_Aires"
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "<your-local-mysql-password>"
.\mvnw.cmd spring-boot:run
```

Email and SMS integrations are optional for startup. Configure `MAIL_USERNAME`,
`MAIL_PASSWORD`, `TWILIO_ACCOUNT_SID`, `TWILIO_AUTH_TOKEN`, and
`TWILIO_PHONE_NUMBER` in the environment when those integrations are needed.
Never commit real credentials or tokens.
