
1. Payment lifecycle

                 CREATED
                    │
                 PENDING
                    │
     ┌──────────┬───┴────┬──────────┐
     │          │        │          │
SUCCESS    FAILED   CANCELLED   EXPIRED

2. Structure

External App A        External App B
Subscription          Product Purchase
│                     │
└──────────┬──────────┘
           │
Create Payment API
           │
           ▼
┌─────────────────────────┐
│       ADMINISTRATE      │
│                         │
│   Application Identity  │
│           │             │
│   Invoice Registration  │
│           │             │
│    Payment Processing   │
│           │             │
│     Payment Gateway     │
│           │             │
│     Transaction Logs    │
│           │             │
│     Admin Dashboard     │
└───────────┬─────────────┘
            │
      PayNet Gateway
       /          \
      /            \
Dummy PayNet      Real PayNet
(M2)             (Future)

3. Payment happy flow
   App A, subscription costing RM29.90 monthly.
   
   Step 1 — Customer selects a subscription
   
   App A
   Customer: USER-1001
   Subscription: Premium
   Invoice: INV-2026-001
   Amount: RM29.90
   
   Step 2 — App A requests payment creation
   
   Its backend sends an authenticated request to Administrate.
   Proposed endpoint:
   POST /api/v1/payments
   Authorization: Bearer <application-credential>
   Idempotency-Key: 564e9ef0-7365-4987-ba40-b6fa8d973b80b
   Content-Type: application/json
   {
   "invoiceRef": "INV-2026-001",
   "customerRef": "USER-1001",
   "amountSen": 2990,
   "currency": "MYR"
   }
   Notice that:
- The application's identity comes from its authenticated credentials.
- The amount comes from the application's backend.
- The customer reference belongs to the external application.
- The application cannot specify the payment status.
  
  Step 3 — Administrate registers the payment
  
  Administrate creates the invoice record, payment attempt and initial transaction logs.
  The proposed API response:
  {
  "paymentId": "68ffdb80-0993-47bd-a551-4274d33bff28",
  "invoiceRef": "INV-2026-001",
  "status": "PENDING",
  "amountSen": 2990,
  "currency": "MYR",
  "simulated": true,
  "checkoutUrl": "https://administrate.example/checkout/652efbe6-78a1-43c3-9ee8-5f9c60835d83"
  }
  
  Step 4 — Customer is redirected to Administrate
  
  The customer encounters our simulated payment page.
  ┌──────────────────────────────────┐
  │          DUMMY PAYNET            │
  │          Simulation Mode         │
  │                                  │
  │ Merchant        App A            │
  │ Invoice         INV-2026-001     │
  │ Amount          RM 29.90         │
  │                                  │
  │ Select Bank                      │
  │ [ Dummy Bank A              ▼ ]  │
  │                                  │
  │ [ Approve Payment ]              │
  │ [ Reject Payment  ]              │
  │ [ Cancel Payment  ]              │
  │                                  │
  └──────────────────────────────────┘
  Step 5 — Administrate verifies the payment
  
  Administrate retrieves the simulator's stored result and verifies:
- Merchant payment reference.
- Provider checkout identity.
- Provider transaction reference.
- Amount.
- Currency.
- Payment status.
  It then updates the payment and records the corresponding event.
  
  Step 6 — Customer returns to App A
  
  App A's backend retrieves the payment status:
  GET /api/v1/payments/{paymentId}
  App A activates the subscription after verifying the successful payment against its invoice.
  Important: A browser redirect containing ?status=SUCCESS must never be sufficient to activate a subscription.