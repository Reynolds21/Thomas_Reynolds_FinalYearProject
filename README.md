# Thomas_Reynolds_Final_Year_Project



## Project Brief
Investigating the Background Behind News Stories
Summary
Given a news story, this project aims to develop a system that retrieves related articles providing important context or background information. The motivation is to help readers better understand or learn more about the story based on the most relevant alternative sources available.
Description
The primary goal of this project is to develop a search system that helps users contextualise news articles while they read them. Many popular news websites link to related articles in a sidebar, at the end of an article, or within the text itself. These links provide additional context and background information about the main article. This project will focus on a specific case of linking: recommending articles that a user should read next to improve their understanding by providing deeper context, based on the article currently being read (the "query" article). The project will make use of the popular Apache Lucene search library, evaluating different methods for this background linking task. Additionally, there is potential for developing a web interface to support the evaluation process.
Objectives
Core Objectives
Data preprocessing 
Indexing with Lucene
Initial search experiments with standard retrieval models in Lucene
Evaluation of standard retrieval models
Query expansion experiments
Comparative analysis of different retrieval models and different query expansion models

Advanced Objectives
More complex query expansion methods using relevance feedback
Resources
Tools & Libraries
Apache Lucene (either 5.3 or 8.11) - https://lucene.apache.org/


Reading Materials
Fundamentals of IR and Apache Lucene
https://drive.google.com/file/d/10xwTb1ZBCrIQoeb8FhAbPBYv4-NaXXH2/view?usp=sharing
Papers
Overview papers for 2018, ‘19 and ‘20
https://drive.google.com/drive/folders/1e7ul5njNueIzaslWTUWNC1X9PppQRr56?usp=sharing
They didn’t publish any overview paper in 2021. However, you can find all the working notes (i.e. all the groups participated in the task in that year) in the link below by searching with the keyword “news”.
https://dblp.org/db/conf/trec/trec2021.html

Datasets
TREC News: Background Linking Task - http://trec-news.org
Corpus + topics (or queries) + relevance judgements (or ground truth) - 
https://drive.google.com/file/d/1l-RS6ZCwbnPSo7CxyQ5Q6SCMkXGrXDd3/view?usp=sharing
Look into ./data for the collection which is in JSON format.
./topics contains all the queries by year (211 queries in total).
./qrels has that relevance judgements by year 
(scores: 0=non-relevant, >0=relevant)
Documents are manually judged by NIST assessors on the following scale: 
0. The linked document provides little or no useful background information. 
2. The linked document provides some useful background or contextual information that would help the user understand the broader story context of the query article. 
4. The document provides a significantly useful background .
8. The document provides essential useful background 
16. The document MUST appear in an explainer box or list of context links, otherwise critical context is missing.
Others?

Project Infrastructure
CS Gitlab - https://csgitlab.ucd.ie
Overleaf - https://www.overleaf.com
Netbeans IDE - https://netbeans.apache.org/






## Add your files

- [ ] [Create](https://docs.gitlab.com/ee/user/project/repository/web_editor.html#create-a-file) or [upload](https://docs.gitlab.com/ee/user/project/repository/web_editor.html#upload-a-file) files
- [ ] [Add files using the command line](https://docs.gitlab.com/ee/gitlab-basics/add-file.html#add-a-file-using-the-command-line) or push an existing Git repository with the following command:

```
cd existing_repo
git remote add origin https://csgitlab.ucd.ie/thomasreynolds1/thomas_reynolds_final_year_project.git
git branch -M main
git push -uf origin main
```

## Integrate with your tools

- [ ] [Set up project integrations](https://csgitlab.ucd.ie/thomasreynolds1/thomas_reynolds_final_year_project/-/settings/integrations)

## Collaborate with your team

- [ ] [Invite team members and collaborators](https://docs.gitlab.com/ee/user/project/members/)
- [ ] [Create a new merge request](https://docs.gitlab.com/ee/user/project/merge_requests/creating_merge_requests.html)
- [ ] [Automatically close issues from merge requests](https://docs.gitlab.com/ee/user/project/issues/managing_issues.html#closing-issues-automatically)
- [ ] [Enable merge request approvals](https://docs.gitlab.com/ee/user/project/merge_requests/approvals/)
- [ ] [Set auto-merge](https://docs.gitlab.com/ee/user/project/merge_requests/merge_when_pipeline_succeeds.html)

## Test and Deploy

Use the built-in continuous integration in GitLab.

- [ ] [Get started with GitLab CI/CD](https://docs.gitlab.com/ee/ci/quick_start/index.html)
- [ ] [Analyze your code for known vulnerabilities with Static Application Security Testing(SAST)](https://docs.gitlab.com/ee/user/application_security/sast/)
- [ ] [Deploy to Kubernetes, Amazon EC2, or Amazon ECS using Auto Deploy](https://docs.gitlab.com/ee/topics/autodevops/requirements.html)
- [ ] [Use pull-based deployments for improved Kubernetes management](https://docs.gitlab.com/ee/user/clusters/agent/)
- [ ] [Set up protected environments](https://docs.gitlab.com/ee/ci/environments/protected_environments.html)

***

# Editing this README

When you're ready to make this README your own, just edit this file and use the handy template below (or feel free to structure it however you want - this is just a starting point!). Thank you to [makeareadme.com](https://www.makeareadme.com/) for this template.

## Suggestions for a good README
Every project is different, so consider which of these sections apply to yours. The sections used in the template are suggestions for most open source projects. Also keep in mind that while a README can be too long and detailed, too long is better than too short. If you think your README is too long, consider utilizing another form of documentation rather than cutting out information.

## Name
Choose a self-explaining name for your project.

## Description
Let people know what your project can do specifically. Provide context and add a link to any reference visitors might be unfamiliar with. A list of Features or a Background subsection can also be added here. If there are alternatives to your project, this is a good place to list differentiating factors.

## Badges
On some READMEs, you may see small images that convey metadata, such as whether or not all the tests are passing for the project. You can use Shields to add some to your README. Many services also have instructions for adding a badge.

## Visuals
Depending on what you are making, it can be a good idea to include screenshots or even a video (you'll frequently see GIFs rather than actual videos). Tools like ttygif can help, but check out Asciinema for a more sophisticated method.

## Installation
Within a particular ecosystem, there may be a common way of installing things, such as using Yarn, NuGet, or Homebrew. However, consider the possibility that whoever is reading your README is a novice and would like more guidance. Listing specific steps helps remove ambiguity and gets people to using your project as quickly as possible. If it only runs in a specific context like a particular programming language version or operating system or has dependencies that have to be installed manually, also add a Requirements subsection.

## Usage
Use examples liberally, and show the expected output if you can. It's helpful to have inline the smallest example of usage that you can demonstrate, while providing links to more sophisticated examples if they are too long to reasonably include in the README.

## Support
Tell people where they can go to for help. It can be any combination of an issue tracker, a chat room, an email address, etc.

## Roadmap
If you have ideas for releases in the future, it is a good idea to list them in the README.

## Contributing
State if you are open to contributions and what your requirements are for accepting them.

For people who want to make changes to your project, it's helpful to have some documentation on how to get started. Perhaps there is a script that they should run or some environment variables that they need to set. Make these steps explicit. These instructions could also be useful to your future self.

You can also document commands to lint the code or run tests. These steps help to ensure high code quality and reduce the likelihood that the changes inadvertently break something. Having instructions for running tests is especially helpful if it requires external setup, such as starting a Selenium server for testing in a browser.

## Authors and acknowledgment
Show your appreciation to those who have contributed to the project.

## License
For open source projects, say how it is licensed.

## Project status
If you have run out of energy or time for your project, put a note at the top of the README saying that development has slowed down or stopped completely. Someone may choose to fork your project or volunteer to step in as a maintainer or owner, allowing your project to keep going. You can also make an explicit request for maintainers.
