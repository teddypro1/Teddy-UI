# Teddy-UI — Build History 01

এই ফাইলে সর্বোচ্চ ১০টি confirmed successful build-এর বিস্তারিত রাখা হবে। এখানে “Build” বলতে একটি meaningful code-change commit এবং সেই commit-এর পর CodeAssist-এ সফল Build ও user confirmation—দুটিই বোঝায়।

## Build log

এখনো কোনো confirmed successful build নথিভুক্ত হয়নি।

## Entry template

প্রতিটি confirmed build-এর জন্য নিচের তথ্য লিখতে হবে:

- **Build number:**
- **Date:**
- **Commit message:**
- **Commit SHA:**
- **Changed files:**
- **কী পরিবর্তন করা হয়েছে:**
- **কেন পরিবর্তন করা হয়েছে:**
- **Implementation details:**
- **Build result:** CodeAssist Build Successful (user-confirmed)
- **Preview/device verification:** user যা নিশ্চিত করেছেন; না হলে Pending
- **Known limitations / follow-up:**
- **পরবর্তী কাজ:**

## File rotation

এই ফাইলে ১০টি confirmed successful build পূর্ণ হলে আর নতুন entry এখানে যোগ করা যাবে না। তখন Build-History-02.md তৈরি করে পরবর্তী build সেখানে লিখতে হবে এবং MASTER_DOCUMENTATION.md-এর Current Build-History link আপডেট করতে হবে। পরবর্তী ফাইলগুলো একই নিয়মে 03, 04 ইত্যাদি হবে।

Failed, pending বা user-confirmation না পাওয়া build-কে successful build হিসেবে গণনা করা যাবে না।