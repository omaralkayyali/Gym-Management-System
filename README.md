# Gym Management System

A desktop application built with **Java Swing** for managing a gym: members, subscriptions and trainers.
Course project for **Visual Programming (0130232)** – Al-Zaytoonah University of Jordan.

## Project phases

| Phase | Deliverable | Folder |
|---|---|---|
| 1 | Requirements document | [`Phase1-Requirements`](Phase1-Requirements) |
| 2 | Wireframes (draw.io) | [`Phase2-Wireframes`](Phase2-Wireframes) |
| 3 | Java Swing prototype (non-functional) | [`Phase3-Swing-Prototype`](Phase3-Swing-Prototype) – source code in [`src`](src) |
| 4 | Fully functional system (database) | In progress |

Each phase folder has the Word document (and a PDF copy). The document of every phase adds a new section to the previous one.

## Screens

| Screen | Description |
|---|---|
| Login | Username, password and role (Admin / Receptionist) |
| Dashboard | Side menu, statistics and subscriptions expiring soon |
| Members | Add, update, delete and search members |
| Subscriptions | Create, renew and cancel subscriptions, filter by status |
| Trainers | Manage trainers (admin only) |

![Login](Phase3-Swing-Prototype/screenshots/01-login.png)
![Dashboard](Phase3-Swing-Prototype/screenshots/02-dashboard.png)
![Members](Phase3-Swing-Prototype/screenshots/03-members.png)
![Subscriptions](Phase3-Swing-Prototype/screenshots/04-subscriptions.png)
![Trainers](Phase3-Swing-Prototype/screenshots/05-trainers.png)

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
