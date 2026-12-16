# Run TaskFlow AI on Windows

1. Install Java 17+, Maven, Node.js 18+, and MongoDB Community Server.
2. Start the MongoDB service.
3. Open PowerShell in this project folder.
4. Backend:
   ```powershell
   cd backend
   $env:JWT_SECRET="UseYourOwnRandomSecretAtLeast32CharactersLong"
   mvn spring-boot:run
   ```
5. Open a second PowerShell window:
   ```powershell
   cd frontend
   npm install
   npm run dev
   ```
6. Visit `http://localhost:5173`, register, then create a task.

Keep both terminals open while using the application.
