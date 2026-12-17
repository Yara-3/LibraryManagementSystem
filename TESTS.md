# Test Cases — Bayt Al Hekma Library Management System

| # | Test Case | Action / Input | Expected Result | Actual Result |
|---|---|---|---|---|
| 1 | Successful borrow and return with late fee | Student `101` borrows Book `201`, then returns it `6` days late | Book becomes available (`0`), Student held count becomes `0/3`, fee displays `EGP 3.00` | **Passed:** Book status returned to Available, held count `0/3`, and `Late fee: EGP 3.00` displayed. |
| 2 | On-time return | Student `101` borrows Book `201`, then returns it `0` days late | Fee displays `EGP 0.00`, book becomes available, and held count decreases by 1 | **Passed:** `Late fee: EGP 0.00` displayed and both records updated properly. |
| 3 | Borrow an already borrowed item | Teacher `102` tries to borrow Book `201` currently held by Student `101` | Action rejected with a clear message; both records remain unchanged | **Passed:** Rejected with `"Item is already borrowed by Member ID 101"` and no changes made. |
| 4 | Return item using wrong member ID | Teacher `102` tries to return Book `201` currently held by Student `101` | Action rejected with a clear message; both records remain unchanged | **Passed:** Rejected with `"Item is held by Member ID 101, not 102"` and records unchanged. |
| 5 | Student tries to borrow a 4th item | Student `101` (already holding `3/3` items) attempts to borrow a 4th item | Action rejected due to reaching the 3-item limit; records unchanged | **Passed:** Rejected with `"Member has reached their limit (3 items)"` and held count stayed `3/3`. |
| 6 | Teacher tries to borrow a 6th item | Teacher `102` (already holding `5/5` items) attempts to borrow a 6th item | Action rejected due to reaching the 5-item limit; records unchanged | **Passed:** Rejected with `"Member has reached their limit (5 items)"` and held count stayed `5/5`. |
| 7 | Magazine returned late | Member returns Magazine `202` `4` days late | Fee calculated as `4 × 0.25 = EGP 1.00` | **Passed:** `Late fee: EGP 1.00` displayed and records updated. |
| 8 | DVD returned late | Member returns DVD `203` `10` days late | Fee calculated as `10 × 1.00 = EGP 10.00` | **Passed:** `Late fee: EGP 10.00` displayed and records updated. |
| 9 | Letters entered where a number is expected | Enter `"abc"` in menu selection, ID, grade, or late days prompt | Clear error message displayed and program continues without crashing | **Passed:** `"Invalid input!"` message shown and prompt repeated safely without crashing. |
| 10 | Duplicate ID or full array | Attempt to add an item/member with an existing ID or add an 11th record | Rejected with a clear explanation; new record is not stored | **Passed:** Rejected with duplicate ID / full storage message and array count remained unchanged. |
