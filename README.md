# ActiveZone – Membership Plan Management System

Java console application demonstrating **abstract classes**, **interfaces**, and **polymorphism**.

## Business Context

ActiveZone sells four types of training membership plans:
- **Gym Membership** – standard gym access with optional sauna
- **Personal Training** – sessions with a trainer at various levels
- **Online Coaching** – remote video consultations and meal plans
- **Corporate Wellness** – company packages with workshops and dashboards

## Class Diagram

```
              «interface»          «interface»        «interface»
               Billable            RemoteAccess        Freezable
                  ▲                    ▲                   ▲
                  │                   │                   │
          MembershipPlan (abstract)   │                   │
          ├── implements Billable     │                   │
          │                          │                   │
          ├── GymMembershipPlan ──────┼───────────────────┤ (Freezable)
          ├── PersonalTrainingPlan    │                   │
          ├── OnlineCoachingPlan ─────┤ (RemoteAccess)    │
          └── CorporateWellnessPlan ──┤ (RemoteAccess)    ┤ (Freezable)
```

## Structure

```
src/
├── Billable.java
├── RemoteAccess.java
├── Freezable.java
├── MembershipPlan.java          ← abstract base class
├── GymMembershipPlan.java
├── PersonalTrainingPlan.java
├── OnlineCoachingPlan.java
├── CorporateWellnessPlan.java
└── Main.java
```

## How to Run

```bash
cd src
javac *.java
java Main
```

Requires Java 8 or later.

## Key Concepts

| Concept | Where used |
|---|---|
| Abstract class | `MembershipPlan` – shared state + abstract price logic |
| Abstract methods | `getPlanType()`, `calculateMonthlyNetPrice()` |
| Interface | `Billable`, `RemoteAccess`, `Freezable` |
| Polymorphism | All plans stored in `MembershipPlan[]`, prices calculated via overridden methods |
| `instanceof` | Used in `Main` to check for `RemoteAccess` and `Freezable` capabilities |
| `final` method | `printSummary()` – cannot be overridden in subclasses |

## VAT

Gross price = net price × 1.23 (23% VAT).
