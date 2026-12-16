# MongoDB Schema

Database: `taskflow`.

## `users`
| Field | Type | Description |
|---|---|---|
| `_id` | String/ObjectId | User identifier |
| `name` | String | Display name |
| `email` | String | Login email; application checks duplicates case-insensitively |
| `password` | String | BCrypt hash; never plain text |
| `createdAt` | Date/Instant | Account creation time |

## `tasks`
| Field | Type | Description |
|---|---|---|
| `_id` | String/ObjectId | Task identifier |
| `userId` | String | Owner's user ID |
| `title` | String | Required, max 120 characters |
| `description` | String | Optional details |
| `category` | String | Optional grouping |
| `priority` | String | LOW, MEDIUM or HIGH |
| `status` | String | PENDING, IN_PROGRESS or COMPLETED |
| `deadline` | Date | Optional date |
| `createdAt` | Date/Instant | Creation time |
| `updatedAt` | Date/Instant | Last update time |

Relationship: `tasks.userId` references `users._id`. Task lookup/update/delete methods include the authenticated user's ID to prevent cross-account access.
