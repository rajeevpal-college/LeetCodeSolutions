class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        String[] days = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
        int[] monthDays = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        int totalDays = 0;

        // Step 1: 1971 se (year - 1) tak ke saare complete years ke days add karo
        for (int y = 1971; y < year; y++) {
            totalDays += isLeapYear(y) ? 366 : 365;
        }

        // Step 2: Current year ke (month - 1) tak ke complete months ke days add karo
        for (int m = 1; m < month; m++) {
            totalDays += monthDays[m - 1];
            // Agar current year leap hai aur Feb (month 2) pass ho chuka hai, toh +1
            if (m == 2 && isLeapYear(year)) {
                totalDays += 1;
            }
        }

        // Step 3: Current month ke days add karo
        totalDays += day;

        // Jan 1, 1971 -> totalDays = 1 -> Friday (index 5), isliye +4 offset
        return days[(totalDays + 4) % 7];
    }

    // Leap year check: 4 se divisible ho, par 100 se nahi (except 400 se divisible ho, e.g., 2000)
    private boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }
}