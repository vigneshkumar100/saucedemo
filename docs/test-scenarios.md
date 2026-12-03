# End-to-end test scenario catalogue

Credentials below are the public Sauce Demo sample accounts. Use only for this demo application.

| ID | Priority | Type | Scenario / precondition | Steps (high level) | Expected result | Automation |
|---|---|---|---|---|---|---|
| SD-001 | P0 | Positive | Standard user signs in | Enter `standard_user` and valid password; submit | Inventory page and product list are displayed; no error | Automated |
| SD-002 | P0 | Negative | Locked-out account attempts login | Enter `locked_out_user` and valid demo password | Access denied with clear locked-out message; inventory not shown | Automated |
| SD-003 | P1 | Negative | Invalid username/password | Submit invalid credentials | Login rejected with clear authentication error; user remains on login page | Automated |
| SD-004 | P1 | Negative | Empty username | Submit with username blank | Required-username validation appears; no authenticated session | Manual |
| SD-005 | P1 | Negative | Empty password | Submit with password blank | Required-password validation appears; no authenticated session | Manual |
| SD-006 | P1 | Positive | Add one product to cart | Sign in; add Sauce Labs Backpack | Cart badge increments to 1; product is present in cart | Automated |
| SD-007 | P1 | Positive | Remove product from cart | Add Backpack; open cart; return to inventory and remove | Product is absent and cart badge is cleared | Automated |
| SD-008 | P1 | Positive | Add multiple products | Add two distinct products | Badge count is 2 and both selected products appear in cart | Manual |
| SD-009 | P2 | Positive | Sort price low to high | Select Price (low to high) | First item is the lowest-priced item; list is in ascending price order | Automated (first-item check) |
| SD-010 | P2 | Positive | Sort name A to Z / Z to A | Select each name sort option | Visible product names follow selected lexical order | Manual |
| SD-011 | P1 | Negative | Checkout with missing first name | Add item; checkout; leave first name blank; continue | Checkout blocked and first-name validation shown | Automated |
| SD-012 | P1 | Negative | Checkout with missing last name or postal code | Leave one required field blank and continue | Checkout blocked with field-specific validation | Manual |
| SD-013 | P1 | Positive | Complete checkout | Add Backpack; enter valid customer details; continue; finish | Overview displays selected item; confirmation page confirms order | Automated |
| SD-014 | P1 | Positive | Verify checkout calculations | On overview, compare item subtotal, tax and total | Total equals subtotal plus tax (within currency rounding); values are non-negative | Automated |
| SD-015 | P2 | Positive | Cancel checkout | Start checkout and select Cancel | User returns to cart; selected items remain intact | Manual |
| SD-016 | P2 | Positive | Logout | Sign in; open menu; logout | Login page displayed; protected inventory is not accessible without signing in | Manual |
| SD-017 | P2 | Negative | Attempt direct inventory URL without login | Clear session; navigate directly to `/inventory.html` | User is redirected/denied and cannot view inventory | Manual |
| SD-018 | P2 | Resilience | Problem user inventory behaviour | Sign in as `problem_user`; inspect product images/actions and complete a basic cart flow | Any visual/functional inconsistency is captured as a known-account defect; no false pass based solely on page load | Manual |

## Automation selection rationale

The automated subset is SD-001, SD-002, SD-003, SD-006, SD-007, SD-009, SD-011, SD-013 and SD-014 (SD-013 and SD-014 are asserted in the same end-to-end test). It covers the main happy path, access-control failure, invalid authentication, cart integrity, a high-value catalogue operation, mandatory-field validation and financial arithmetic. These checks are repeatable, observable through the UI and provide strong regression value.

The remaining scenarios are retained in the catalogue because they add useful edge coverage, but are lower priority for a time-boxed first iteration or need broader assertions (for example, full list ordering, session semantics and the deliberately problematic demo account). They are candidates for the next automation increment.
