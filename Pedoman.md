# FINAL PROJECT GUIDELINES

## MOBILE APPLICATION DEVELOPMENT 2026

### A. Description

The final examination for the Mobile Application Development course will be conducted in the form of a project to assess students' knowledge of the entire course material in accordance with CPMK 1 through CPMK 4.

### B. General Requirements

1. The project must be completed individually.
2. Each student's project must be unique (projects between students must not be the same).
3. Late submission of the final examination project is not permitted.
4. Students are required to attend the project presentation according to the predetermined schedule.
5. If a student does not attend the final project presentation without providing an explanation, the student will be considered not to have taken the final examination.
6. If a student commits academic misconduct, the maximum grade the student will receive is D.
7. If a technology other than Jetpack Compose is used, the student will receive a grade of 0 because the material taught is Jetpack Compose.
8. For the final project theme, please access the Google Form link that will be provided on Myklass in the 8th meeting.
9. The project must be the same as / aligned with the SRS. If there is any inconsistency between the project and the SRS, the grade will be reduced by 50%.

### C. Technical Requirements

1. There must be at least one progress update every week on GitHub. The update must be included in the `.readme`, and a commit is mandatory.

- Create a repository named `4LastDigitsOfStudentID_ProjectName`.
- The minimum number of commits is 30.
- Using more than one branch is allowed.

### D. Minimum Application Feature Requirements

The application must include the implementation of all the following main learning materials:

| No. | Category | Minimum Requirements |
|---:|---|---|
| 1 | Authentication | Implementation of login and registration, Access Token (JWT), and Refresh Token. |
| 2 | Authorization | Role-based UI or restricted access to certain features. At least 1 role level is required, and more than 1 role is allowed. |
| 3 | Navigation and Routing | A multi-page app must use Navigator Compose only. |
| 4 | State Management | Must use MVVM. |
| 5 | Tables/Data | At least 4 main data entities must be stored, connected to one another, and displayed in the UI. Each entity must have dynamic fields. |
| 6 | Features | There must be at least 5 features with full CRUDS methods (Create, Read, Update, Delete, Search), for both local entities and data from an API. |
| 7 | REST API Integration | The application must make requests to and parse JSON from a REST API (either a public API or a self-developed backend). |
| 8 | Database | The database must be at least MySQL. If PostgreSQL is used, a Cloud Database is allowed. Room Database is prohibited. |
| 9 | File Storage | Save and read local files. |
| 10 | UI/UX | A mature UI/UX implementation using Jetpack Compose only. |

### E. Technical Instructions

The following are the technical instructions:

1. Each student will be given an individual schedule for the project presentation.
2. Students will be given 15–30 minutes for the presentation, consisting of a project explanation, demo, and interview.
3. Students must arrive 15 minutes before their presentation time.
4. When entering the room, the project must already be running.
5. Students must update the feature status in the GitHub README throughout the project development process.

### F. Assessment

#### 1. Application Functionality – 45%

| Sub-Aspect | Weight | Description |
|---|---:|---|
| Required Feature Implementation | 25% | The main features work according to the requirements: login/registration, CRUDS, database, API, etc. |
| Navigation, Application Flow, and Validation | 10% | Navigation between pages is clear, data is transferred correctly, forms have validation, and the flow is not confusing. |
| Free of Fatal Bugs During the Demo | 10% | No crashes or major errors occur while the application is running during the demo. |

#### 2. Architecture & Code Quality – 15%

| Sub-Aspect | Weight | Description |
|---|---:|---|
| Proper MVVM Implementation | 10% | State management is separated from the UI. |
| Code Cleanliness & Consistency | 5% | Variable naming, folder structure, and coding style are neat and professional. |

#### 3. Project Progress Report (GitHub) – 10%

| Sub-Aspect | Weight | Description |
|---|---:|---|
| GitHub | 10% | Active and gradual commitment (≥30 commits), an organized repository, and a README are required. Do not push the entire project at once. If the project is pushed all at once in a single occurrence, the project progress report score will be 0. |

#### 4. Presentation & Interview – 30%

| Sub-Aspect | Weight | Description |
|---|---:|---|
| Application Explanation and Demo | 7% | The presentation is well-structured, and the student is able to explain the application's features and flow. The demo runs without major obstacles. |
| Technical Interview | 18% | Answers technical questions related to features, architecture, logical flow, technology choices, etc. |
| Professional Attitude & Preparedness | 5% | Arrives on time, has the project ready to run when it is the student's turn, and communicates smoothly. |
