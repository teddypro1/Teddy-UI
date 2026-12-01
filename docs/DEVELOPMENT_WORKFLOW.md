# Teddy-UI — Development & Handover Workflow

এই নিয়ম প্রতিটি ভবিষ্যৎ ChatGPT conversation-এ অনুসরণ করতে হবে। User-কে বারবার docs update মনে করিয়ে দিতে বলা যাবে না।

## A. Before starting a task

1. Read Master, README, this file, Changelog, Features, current Build History and relevant Architecture/Testing/Bug/Decision records.
2. Inspect live GitHub main HEAD, recent commits, tree and exact source files. Never trust stale paths or SHAs.
3. Identify goal, scope, relevant Feature ID, new Change ID, acceptance criteria and risks.
4. Requirement implementation বদলে দিতে পারে এমনভাবে ambiguous হলে coding-এর আগে একটি focused question করুন।
5. Reason ছাড়া dependency বা scope বাড়াবেন না।

## B. During implementation

1. Smallest coherent change করুন; unrelated user edits preserve করুন।
2. Live source-এর package, path ও project conventions মেনে চলুন।
3. Actual project config দেখে compile/runtime/API compatibility বিবেচনা করুন।
4. Changed path এবং old behavior → new behavior record করুন।
5. Source structure/behavior materially বদলালেই Architecture/Feature/Bug/Decision docs update করুন।

## C. Commits and documentation sync

Meaningful app change-এর জন্য:
1. main branch-এ focused code commit তৈরি করুন; সম্ভব হলে commit message-এ Change ID দিন, যেমন CHG-001 Add centered button and toast।
2. Changelog-এ code SHA, changed files, purpose, behavior, implementation ও verification state লিখুন।
3. Master-এ latest code commit, current status ও next action update করুন।
4. Relevant Feature/Architecture/Bug/Testing record update করুন।
5. Documentation sync আলাদা commit করুন। Code SHA এবং docs SHA দুটোই record করুন। Docs-only commit app build নয়।
6. Commit-এর পর files ও branch HEAD fetch করে verify করুন।

শুধু docs change হলে একটি focused docs commit করুন। সেটি app Build History entry নয়।

## D. After every commit: CodeAssist Pull + correct next action

প্রতিটি GitHub commit-এর পর user-কে CodeAssist → Source Control → Pull (বা CodeAssist-এর সমতুল্য Pull action) করতে বলুন। আগে থেকেই sync হয়েছে বলবেন না।

| Change type | User-এর next action |
|---|---|
| Kotlin source, Compose UI, AndroidManifest, XML/resource, module/build config, dependency, build scripts | Pull, তারপর Build। Visible UI হলে Build successful হওয়ার পর Live Preview বা device run-এ যাচাই। |
| Preview-only composable/layout iteration, নতুন commit ছাড়াই IDE-তে preview করা হচ্ছে এবং project আগে build হয়েছে | Live Preview। Preview compile error হলে Build এবং error report। |
| Documentation/Markdown only | Pull, updated documents review। App Build দরকার নেই; Markdown review-এর জন্য Live Preview নয়। |
| Comments-only/source formatting, behavior বা compile impact নেই | Pull; সাধারণত Build দরকার নেই, তবে compiler issue বা user চাইলে Build। |
| Release/signing/version/build pipeline | Pull, relevant Build/package task; শুধু Live Preview যথেষ্ট নয়। |

সব ক্ষেত্রে generic “Build and Preview” বলবেন না। কাজের ভিত্তিতে একটিমাত্র পরিষ্কার next action বলুন; দুটোই দরকার হলে order ও reason বলুন।

## E. Verification evidence

আলাদাভাবে track করুন:
- GitHub commit exists
- CodeAssist Build result
- Compose Live Preview result
- Emulator/physical-device runtime test
- Automated tests
- Release/package installation

Status: Not Run, Pending User, Passed, Failed, Not Applicable। সম্ভব হলে date ও exact tested commit লিখুন। Preview render Build বা runtime behavior প্রমাণ করে না; successful Build সব runtime behavior প্রমাণ করে না।

## F. If Build or Preview fails

1. Exact error/log/screenshot এবং tested commit জিজ্ঞেস করুন।
2. TESTING.md-এ Failed/Investigating attempt লিখুন; successful Build History-তে নয়।
3. Focused fix commit ও docs sync করুন।
4. Pull করে relevant verification repeat করতে বলুন।
5. Successful retest confirm হলেই failure close করুন।

## G. When user confirms success

1. একাধিক commit থাকলে কোন commit test হয়েছে নিশ্চিত করুন; unclear হলেই প্রশ্ন করুন।
2. Current Build History-তে next global build number ও complete entry লিখুন।
3. TESTING, FEATURES এবং Master update করুন।
4. ১০টি পূর্ণ হলে next numbered file তৈরি ও links update করুন।
5. Docs commit verify করুন; docs commit-এর জন্য app Build আবার চাইবেন না।

## H. End-of-task handover

প্রতিটি task response-এ বলুন:
- কী পরিবর্তন হয়েছে
- Code SHA এবং docs SHA (যদি প্রযোজ্য)
- Changed source paths
- Pull instruction
- Exact next action: Build / Live Preview / device test / docs review / none
- User-এর কাছ থেকে কী confirmation দরকার
- পরবর্তী task

Remote commit pulled, built, previewed, tested বা released হয়েছে—এমন দাবি করবেন না যদি তা independently confirm না হয়।
