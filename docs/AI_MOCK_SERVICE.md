# Mock AI service

The assignment allows a documented mock AI service when an external AI key is unavailable.

## Endpoints
- `POST /api/ai/description`: returns a task description template based on the title.
- `POST /api/ai/breakdown`: returns a predefined five-step checklist using the task title.

## Implementation and limitations
`MockAiService` uses deterministic Java logic and templates. It does not call a remote model, send user data to a third party, or require an API key. The frontend labels the feature as mock AI and displays a notice. It is not generative AI and suggestions are generic. A real provider can later replace this service behind the same API contract, with credentials kept in environment variables.
