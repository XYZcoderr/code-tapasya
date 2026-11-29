import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display the one-time menu. A repeating menu would require a loop,
        // which is intentionally outside the Phase 1 learning scope.
        System.out.println("========================================");
        System.out.println("       NOVACITY SMART OPERATIONS");
        System.out.println("========================================");
        System.out.println("1. Emergency Response");
        System.out.println("2. Smart Traffic Management");
        System.out.println("3. Electricity Billing");
        System.out.println("4. Facility Access Control");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();

        if (choice == 1) {
            // MODULE A: EMERGENCY RESPONSE MANAGEMENT
            System.out.print("Enter emergency severity: ");
            int severity = scanner.nextInt();

            System.out.print("Is depot available? (1 = Yes, 0 = No): ");
            int depotAvailable = scanner.nextInt();

            System.out.print("Is flood risk present? (1 = Yes, 0 = No): ");
            int floodRisk = scanner.nextInt();

            System.out.print("Does the request have priority authorization? (1 = Yes, 0 = No): ");
            int priorityPass = scanner.nextInt();

            // Validate every field before evaluating business decisions.
            boolean invalidEmergencyInput =
                    severity < 1 || severity > 5
                    || (depotAvailable != 0 && depotAvailable != 1)
                    || (floodRisk != 0 && floodRisk != 1)
                    || (priorityPass != 0 && priorityPass != 1);

            String emergencyDecision;

            if (invalidEmergencyInput) {
                emergencyDecision = "INVALID_REQUEST";
            } else if (depotAvailable == 0) {
                // Depot availability has precedence over response severity.
                emergencyDecision = "DEPOT_UNAVAILABLE";
            } else if (severity == 5) {
                // Critical severity wins even when flood risk is also present.
                emergencyDecision = "CRITICAL_RESPONSE";
            } else if (floodRisk == 1) {
                emergencyDecision = "FLOOD_RESPONSE";
            } else if (severity >= 3 && priorityPass == 1) {
                // Both severity and authorisation are required.
                emergencyDecision = "PRIORITY_RESPONSE";
            } else {
                // Every remaining valid request receives standard response.
                emergencyDecision = "STANDARD_RESPONSE";
            }

            System.out.println("Response Decision: " + emergencyDecision);

        } else if (choice == 2) {
            // MODULE B: SMART TRAFFIC MANAGEMENT
            System.out.print("Enter vehicle count: ");
            int vehicleCount = scanner.nextInt();

            System.out.print("Is an emergency vehicle waiting? (1 = Yes, 0 = No): ");
            int emergencyVehicle = scanner.nextInt();

            System.out.print("Enter signal cycle number: ");
            int cycleNumber = scanner.nextInt();

            // Any invalid field is sufficient to reject the input.
            boolean invalidTrafficInput =
                    vehicleCount < 0 || vehicleCount > 500
                    || (emergencyVehicle != 0 && emergencyVehicle != 1)
                    || cycleNumber < 1 || cycleNumber > 1000;

            String trafficDecision;

            if (invalidTrafficInput) {
                trafficDecision = "INVALID_INPUT";
            } else if (emergencyVehicle == 1) {
                // Emergency priority overrides a maintenance cycle.
                trafficDecision = "EMERGENCY_PRIORITY";
            } else if (cycleNumber % 5 == 0) {
                // A zero remainder means the cycle number is divisible by 5.
                trafficDecision = "MAINTENANCE_MODE";
            } else if (vehicleCount <= 50) {
                trafficDecision = "LOW_CONGESTION";
            } else if (vehicleCount <= 150) {
                // The previous range is already excluded: this means 51..150.
                trafficDecision = "MODERATE_CONGESTION";
            } else {
                // Valid input is at most 500 and the earlier ranges are excluded.
                trafficDecision = "HIGH_CONGESTION";
            }

            System.out.println("Traffic Decision: " + trafficDecision);

        } else if (choice == 3) {
            // MODULE C: ELECTRICITY BILLING
            System.out.print("Enter electricity units consumed: ");
            int units = scanner.nextInt();

            System.out.print("Is the previous bill overdue? (1 = Yes, 0 = No): ");
            int overdue = scanner.nextInt();

            boolean invalidBillingInput =
                    units < 0 || units > 10000
                    || (overdue != 0 && overdue != 1);

            if (invalidBillingInput) {
                System.out.println("INVALID_INPUT");
            } else {
                int energyCharge;

                // Progressive slabs: each rate applies only to its own units.
                if (units <= 100) {
                    energyCharge = units * 3;
                } else if (units <= 300) {
                    energyCharge = (100 * 3) + ((units - 100) * 5);
                } else {
                    energyCharge = (100 * 3) + (200 * 5) + ((units - 300) * 7);
                }

                // The fixed service charge applies to every valid bill.
                int serviceCharge = 50;

                // The overdue penalty is either 100 or zero.
                int overduePenalty;
                if (overdue == 1) {
                    overduePenalty = 100;
                } else {
                    overduePenalty = 0;
                }

                int totalBill = energyCharge + serviceCharge + overduePenalty;

                // An itemized bill makes each part of the calculation visible.
                System.out.println("Energy Charge: Rs. " + energyCharge);
                System.out.println("Service Charge: Rs. " + serviceCharge);
                System.out.println("Overdue Penalty: Rs. " + overduePenalty);
                System.out.println("Total Bill: Rs. " + totalBill);
            }

        } else if (choice == 4) {
            // MODULE D: FACILITY ACCESS CONTROL
            System.out.print("Enter visitor age: ");
            int age = scanner.nextInt();

            System.out.print("Enter visitor type (1 = Resident, 2 = Staff, 3 = Guest): ");
            int visitorType = scanner.nextInt();

            System.out.print("Is the identity document valid? (1 = Yes, 0 = No): ");
            int validId = scanner.nextInt();

            System.out.print("Is the facility restricted? (1 = Yes, 0 = No): ");
            int restrictedFacility = scanner.nextInt();

            boolean invalidFacilityInput =
                    age < 0 || age > 120
                    || visitorType < 1 || visitorType > 3
                    || (validId != 0 && validId != 1)
                    || (restrictedFacility != 0 && restrictedFacility != 1);

            String accessDecision;

            if (invalidFacilityInput) {
                accessDecision = "INVALID_INPUT";
            } else if (validId == 0) {
                // Identity validation precedes all access permissions.
                accessDecision = "DENIED_INVALID_ID";
            } else if (restrictedFacility == 1 && visitorType != 2) {
                // Only staff may enter a restricted facility in this model.
                accessDecision = "DENIED_RESTRICTED";
            } else if (visitorType == 3 && age < 18) {
                // Only a guest younger than 18 requires an escort.
                accessDecision = "ESCORT_REQUIRED";
            } else {
                accessDecision = "ACCESS_GRANTED";
            }

            System.out.println("Access Decision: " + accessDecision);

        } else {
            // Every integer menu value outside 1..4 is invalid.
            System.out.println("INVALID_MODULE");
        }

        // One module has completed; no more input is required.
        scanner.close();
    }
}
