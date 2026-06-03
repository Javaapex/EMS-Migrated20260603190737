**Test Plan for Migrated Java Project**

### Unit Test Inventory

| Class/Function | Description | Assertion |
| --- | --- | --- |
| `AttendanceService.markAttendance` | Marks attendance for an employee | AttendanceDTO is created and saved successfully |
| `AttendanceService.getAttendanceById` | Retrieves attendance by ID | AttendanceDTO is retrieved successfully |
| `DocumentService.uploadDocument` | Uploads document for an employee | DocumentDTO is created and saved successfully |
| `DocumentService.listByEmployee` | Retrieves documents for an employee | List of DocumentDTOs is retrieved successfully |

### Automated Test Plan

#### Integration/API Checks

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Attendance API | Mark attendance, retrieve by ID, and get attendance by employee and date | Successful API responses with correct data |
| Document API | Upload document, list by employee, and download document | Successful API responses with correct data |

#### Regression Suite

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Attendance CRUD | Create, read, update, and delete attendance | Successful CRUD operations |
| Document CRUD | Create, read, update, and delete document | Successful CRUD operations |

### Manual Test Cases

| Test Case | Steps | Expected Result |
| --- | --- | --- |
| Mark Attendance | 1. Log in as employee, 2. Click "Mark Attendance" button, 3. Enter attendance details | Attendance is marked successfully and displayed on dashboard |
| Get Attendance by ID | 1. Log in as employee, 2. Click "Get Attendance" button, 3. Enter attendance ID | Attendance details are displayed successfully |
| Get Attendance by Employee and Date | 1. Log in as employee, 2. Click "Get Attendance" button, 3. Enter employee ID and date | Attendance details are displayed successfully |
| Upload Document | 1. Log in as employee, 2. Click "Upload Document" button, 3. Select file and enter document details | Document is uploaded successfully and displayed on dashboard |
| List Documents by Employee | 1. Log in as employee, 2. Click "List Documents" button, 3. Select employee ID | List of documents is displayed successfully |

### Version-Migration Focus

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Dependency Version Change | Update dependencies to new versions | No compilation errors, no runtime issues |
| Runtime Version Change | Update runtime environment to new version | No runtime errors, no issues with API responses |
| Database Schema Change | Update database schema to new version | No database errors, no issues with data retrieval |
| API Response Format Change | Update API response format to new version | No issues with API responses, correct data is displayed |