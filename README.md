# SalesFlow ERP

Android-first FMCG sales application focused on the salesman workflow.

## Initial scope
- Salesman login and logout
- Daily sales dashboard
- Outlet/customer management
- Product catalogue and order booking
- Order history and payment collection
- Daily visits and attendance
- Sales target and achievement
- Expense entry and profile

## Planned architecture
- Kotlin + Jetpack Compose Android app
- Firebase Authentication
- Cloud Firestore with strict business/tenant isolation
- Offline-first local storage and background sync

## Security requirements
- Each salesman is assigned to a business by an administrator.
- The client cannot select or change its own business/tenant ID.
- Firestore Security Rules must enforce tenant membership on every read and write.
- Never commit passwords, API secrets, or admin credentials.

## Project status
Initial documentation only. App implementation, authentication, database integration, security rules, testing, and APK build are pending.
