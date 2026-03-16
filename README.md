## SE333 Final Project — AI-Assisted Agentic Testing with MCP

### Project Overview
This project uses Model Context Protocol (MCP), JaCoCo, and GitHub-based iteration to support AI-assisted software testing. I used Spring Petclinic as the application under analysis, removed the starter tests, added a seed smoke test, and then iteratively added focused tests.

### Technical Stack
- Python
- Java
- Maven / Maven Wrapper
- JaCoCo
- VS Code Chat
- FastMCP
- Git / GitHub
- GitHub MCP Server
- Spring Petclinic

### Repository Structure

```text
final_project_se333_AlexisAguilar/
├── projectAnalyzed/
├── CodeBase/
├── .github/prompts/
├── README.md
├── report/
└── demo/

MCP Tool / API Documentation
se333-MCP-server/add
Starter MCP tool used to verify that VS Code could connect to the server.
Inputs
a (integer)
b (integer)
Output
sum of a + b
Example
input: 1, 2
output: 3
se333-MCP-server/jacoco_parser
Custom MCP tool used to parse JaCoCo XML coverage reports.
Input
xml_path (string): path to a JaCoCo XML report
Output
JSON summary containing overall and package-level coverage information
Example
input: projectAnalyzed/target/site/jacoco/jacoco.xml
output: coverage summary object
GitHub MCP Server
Used to support repository-aware work in VS Code Chat.
Uses in this project
repository access
branch-aware workflow
pull request support
Installation & Configuration Guide
Prerequisites
VS Code with Chat enabled
Node.js 18+
Git
Java 17+
Maven or Maven Wrapper
uv
GitHub account
Setup
Create the Python MCP server project.
Install dependencies with uv.
Run the MCP server with SSE transport.
Add the MCP server to VS Code.
Add the GitHub MCP server to VS Code.
Create a separate final project repository.
Clone Spring Petclinic into projectAnalyzed.
Remove the starter tests.
Add a seed smoke test.
Run JaCoCo and begin iterative testing.
Run the Java Project
From projectAnalyzed:
./mvnw spring-javaformat:apply
./mvnw clean test
./mvnw jacoco:report
Run the MCP Server
From se333-mcp-server:
source .venv/bin/activate
python server.py
Agent Prompt
The main testing prompt is stored in:
.github/prompts/tester.prompt.md
It instructs the agent to run tests, generate JaCoCo, parse coverage, identify gaps, add or improve tests, rerun validation, and iterate.
Iterative Testing Workflow
Run the current test suite.
Generate a JaCoCo report.
Parse the XML report with the custom MCP tool.
Identify lower-covered areas.
Add targeted tests.
Re-run formatting, tests, and JaCoCo.
Commit meaningful improvements.
Repeat.
Trunk-Based Git Workflow
This project used short-lived feature branches instead of committing directly to main.
Example branches:
feature/import-petclinic
feature/remove-starter-tests
feature/add-seed-test
feature/add-tester-prompt
feature/test-iteration-1
feature/test-iteration-2
feature/test-iteration-3
Coverage Improvement Summary
These values were taken from real JaCoCo reports generated from the actual branches.
Seed / initial line coverage: 36%
Final line coverage: 36%
Seed / initial branch coverage: 19%
Final branch coverage: 19%
Seed / initial instruction coverage: 28%
Final instruction coverage: 28%
Seed / initial method coverage: 47%
Final method coverage: 47%
Coverage by Iteration
Seed / initial:
Instruction: 28%
Branch: 19%
Line: 36%
Method: 47%
Iteration 1:
Instruction: 25%
Branch: 19%
Line: 31%
Method: 42%
Iteration 2:
Instruction: 27%
Branch: 19%
Line: 35%
Method: 45%
Iteration 3 / final:
Instruction: 28%
Branch: 19%
Line: 36%
Method: 47%
The branch-by-branch results show that some intermediate iterations dipped before the final branch recovered. That reflects the real iterative workflow and the need to correct some generated tests.
Results
This project demonstrated a working AI-assisted testing workflow. Coverage feedback helped guide what to test next, but generated tests were not always correct on the first try. Human review was needed to fix invalid assumptions, handle formatting and compilation issues, and keep the workflow stable.
Troubleshooting & FAQ
jacoco.xml is missing
Run:
./mvnw clean test
./mvnw jacoco:report
If there are no tests, JaCoCo may not produce execution data.
Formatting blocks the build
Run:
./mvnw spring-javaformat:apply
A generated test breaks compilation
Fix or remove the failing test, then rerun:
./mvnw spring-javaformat:apply
./mvnw clean test
./mvnw jacoco:report
MCP server does not connect
verify the Python MCP server is running
verify the SSE URL is correct
re-add the server in VS Code if needed
Reflection Summary
This project showed that AI can speed up test generation and coverage exploration, but it still needs human oversight. The most useful pattern was small, focused, repeatedly validated changes guided by JaCoCo rather than guesswork.
Final Notes
This project demonstrates AI-assisted testing with MCP integration, JaCoCo feedback, iterative improvement, and Git-based traceability.

Demo Video link:
https://drive.google.com/file/d/1DKBu50CV4KtBtdflnRsx4jrVM_8x74Hu/view?usp=sharing


