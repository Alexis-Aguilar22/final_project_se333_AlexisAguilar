## Reflection Report

### Introduction
This project explored AI-assisted software testing for a Java Spring application using MCP tools, JaCoCo coverage feedback, and Git-based automation. My goal was to build an iterative workflow where an agent could analyze coverage, suggest tests, validate them, and track progress through version control. I used Spring Petclinic.

### Methodology
I first set up the environment by creating a Python MCP server with FastMCP, configuring it with SSE transport, and connecting it to VS Code Chat. I verified it with a simple `add` tool, then extended it with a custom `jacoco_parser` tool to read JaCoCo XML coverage reports.

Next, I created a separate final project repository and imported Spring Petclinic into `projectAnalyzed`. I removed the original starter tests and added a minimal smoke test so JaCoCo could generate execution data.

I then created `.github/prompts/tester.prompt.md` to guide the agent through a repeated workflow: run tests, generate a JaCoCo report, parse the XML, identify uncovered behavior, add or improve tests, rerun formatting and validation, and iterate. I tracked changes through feature branches for setup, the seed test, the prompt, and each testing iteration.

### Results & Discussion
The project showed a working AI-assisted testing workflow. After removing the starter tests, the project began with only a seed smoke test. From there, additional tests were added and validated with repeated Maven and JaCoCo runs.

The most useful part of the process was the coverage feedback loop. Instead of adding random tests, I used JaCoCo results to guide what to test next. This made the process more structured and measurable.

At the same time, AI-generated tests were not always correct. Some failed because they made incorrect assumptions about method signatures or object state. In those cases, I had to fix or remove the failing tests before continuing. I also learned that formatting and build validation mattered just as much as the test ideas themselves.

Overall, the project showed clear progress: the MCP environment was configured successfully, the custom JaCoCo parser was integrated, Spring Petclinic was set up as the project under analysis, starter tests were removed, a seed test was added, multiple passing tests were created, and Git history captured the development process.

### Analysis of Coverage Improvement Patterns
Coverage improvement was gradual and feedback-driven rather than dramatic in one step. The best results came from adding small, focused tests instead of broad speculative ones. When the agent added one targeted test at a time, the project stayed more stable and easier to debug.

The recorded JaCoCo totals also showed that intermediate iterations did not improve every metric smoothly. Some branches dipped before later iterations recovered. That reflects the real nature of iterative development rather than a perfectly clean upward trend.

### Insights from AI-Assisted Development
AI was helpful for generating test ideas quickly and speeding up repetitive testing work. However, human judgment was still necessary to decide whether generated tests were valid, fix incorrect assumptions, handle formatting and build errors, and manage the Git workflow.

A big lesson was that AI worked best as a collaborator, not as a replacement. 
### Recommendations for Future Enhancements
This project could be improved by adding stronger CI quality gates so tests and coverage run automatically on each branch or pull request. Another improvement would be a better testing prompt, since the project showed that broad or risky generated tests were more likely to fail.

### Conclusion
This project demonstrated an AI-assisted testing workflow using MCP tools, JaCoCo feedback, Git-based iteration, and Spring Petclinic. The most important outcome was a repeatable workflow that connected coverage feedback, agent-driven iteration, and version-controlled progress. It also showed that AI can speed up testing, but it still needs human oversight.