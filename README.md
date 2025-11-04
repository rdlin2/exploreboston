# Explore Boston — App README

## Overview
A navigation-driven tour app with 4+ destinations representing places around Boston. Users can explore categories, view lists, and drill down to detail pages while maintaining correct backstack behavior.

## Screens
- **Home Screen**
  - Intro to the app
  - Returning here clears the navigation stack

- **Categories Screen**
  - Shows categories like Museums, Parks, Restaurants

- **List Screen**
  - Displays a list of places for the selected category
  - Uses navigation arguments to pass selected category

- **Detail Screen**
  - Shows details about a specific location using both:
    - String argument (category)
    - Int argument (location ID)

## Navigation
- Uses `rememberNavController()` with navigation split into a separate NavGraph file
- Route strings include both arguments:
  - `"{category}/{locationId}"`
- Stack management:
  - Navigating “Home” uses `popUpTo()` with `inclusive = true`
  - Proper back behavior when drilling into screens

## Shared UI
- Reusable `TopAppBar` or Bottom Bar displayed across screens
- Logic prevents back navigation from Home after a full tour cycle

## AI Usage
Where AI initially misunderstood navigation:

> “Disable Back Button”: AI interpreted this as intercepting the system back button using `BackHandler` and disabling it.
> Correct approach: manage the stack so Home is the only screen left, allowing the system back button to exit the app normally.


