# Gym Management System

A desktop application built with **Java Swing** for managing a gym: members, subscriptions and trainers.
Course project for **Visual Programming (0130232)** – Al-Zaytoonah University of Jordan.

## Project phases

| Phase | Deliverable | Status |
|---|---|---|
| 1 | Requirements document | Done – see `docs/` |
| 2 | Wireframes (draw.io) | Done – see `docs/wireframes/` |
| 3 | Java Swing prototype (non-functional) | Done |
| 4 | Fully functional system (database) | In progress |

## Screens

| Screen | Description |
|---|---|
| Login | Username, password and role (Admin / Receptionist) |
| Dashboard | Side menu, statistics and subscriptions expiring soon |
| Members | Add, update, delete and search members |
| Subscriptions | Create, renew and cancel subscriptions, filter by status |
| Trainers | Manage trainers (admin only) |

![Login](screenshots/01-login.png)
![Dashboard](screenshots/02-dashboard.png)
![Members](screenshots/03-members.png)
![Subscriptions](screenshots/04-subscriptions.png)
![Trainers](screenshots/05-trainers.png)

## How to run

1. Open **NetBeans** (8.2 or newer) with **JDK 8** or newer.
2. `File > Open Project` and choose the `GymManagementSystem` folder.
3. Press **F6** (Run Project). The main class is `gym.GymManagementSystem`.

## Project structure

```
src/gym/GymManagementSystem.java   main class (look and feel + opens the login screen)
src/gym/ui/Theme.java              shared colors, fonts and helper methods
src/gym/ui/LoginFrame.java         login screen
src/gym/ui/DashboardFrame.java     dashboard with the side menu
src/gym/ui/ScreenFrame.java        parent class of the Members, Subscriptions and Trainers screens
src/gym/ui/MembersFrame.java       members screen
src/gym/ui/SubscriptionsFrame.java subscriptions screen
src/gym/ui/TrainersFrame.java      trainers screen
```
