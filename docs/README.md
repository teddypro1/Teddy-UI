# Teddy-UI Documentation Hub

এই folder হলো Teddy-UI-এর project memory ও engineering record। প্রথমে [Master Documentation](MASTER_DOCUMENTATION.md) পড়ুন; সেটি বর্তমান অবস্থা ও পরবর্তী কাজ দেখায়।

## Documentation map

| File | কী পাওয়া যাবে |
|---|---|
| [Master Documentation](MASTER_DOCUMENTATION.md) | Project dashboard, latest commits, current status, next task, handover |
| [Development Workflow](DEVELOPMENT_WORKFLOW.md) | Task, commit, Pull, Build/Preview এবং documentation sync |
| [Changelog](CHANGELOG.md) | প্রতিটি meaningful code change-এর chronological record |
| [Feature Registry](FEATURES.md) | Feature status, acceptance criteria ও source files |
| [Architecture](ARCHITECTURE.md) | Source tree ও technical design |
| [Testing Strategy](TESTING.md) | Build, Preview, device test ও evidence |
| [Bug Tracker](BUGS.md) | Bug, reproduction, fix ও verification |
| [Decision Log](DECISIONS.md) | Technical/product decision ও rationale |
| [Release History](RELEASES.md) | Version, release readiness ও published release |
| [Security & Privacy](SECURITY.md) | Public repository hygiene, secret handling ও commit identity privacy |
| [Build History 01](build-history/Build-History-01.md) | প্রথম ১০টি confirmed successful app build |

## Ground rules

0. Repository Public হলে tracked files, documentation ও commit metadata-কে public ধরে নিন; secret বা ব্যক্তিগত তথ্য commit করবেন না। [Security & Privacy](SECURITY.md) অনুসরণ করুন।

1. GitHub source/commit হলো code-এর source of truth; docs হলো ব্যাখ্যা, পরিকল্পনা ও verification record।
2. Evidence ছাড়া কোনো কাজ complete, Build successful, test passed বা release published বলা যাবে না।
3. প্রতিটি meaningful code commit-এর পর Changelog ও প্রাসঙ্গিক register sync করতে হবে।
4. প্রতিটি commit-এর পর CodeAssist Pull করতে হবে; এরপর change অনুযায়ী Build বা Live Preview বেছে নিতে হবে। [Workflow](DEVELOPMENT_WORKFLOW.md) দেখুন।
5. নতুন chat-এ কাজের আগে Master, Workflow, Changelog, Features, current Build History ও সংশ্লিষ্ট source পড়তে হবে।
6. পুরোনো record মুছবেন না; ভুল হলে correction note যোগ করুন। Change/Feature/Bug/Decision ID স্থায়ী reference।

প্রতি Build-History file-এ ১০টি confirmed successful build থাকবে। পরবর্তী ফাইলগুলো build-history/Build-History-02.md, 03.md ইত্যাদি হবে।
