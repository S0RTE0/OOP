public class FormAnalytics {
    private Form[] forms;

    public FormAnalytics(Form[] forms) {
        this.forms = forms;
    }

    public void printTotalForms() {
        System.out.println("Total forms collected: " + forms.length);
    }

    public void printCountByYear(int year) {
        int count = 0;
        for (int i = 0; i < forms.length; i++) {
            if (forms[i].getBirthYear() == year) count++;
        }
        System.out.println("Forms from year " + year + ": " + count);
    }

    public void printAverageAge() {
        int currentYear = 2026;
        int totalAge = 0;
        for (int i = 0; i < forms.length; i++) {
            totalAge += (currentYear - forms[i].getBirthYear());
        }
        double avgAge = (double) totalAge / forms.length;
        System.out.printf("Average age: %.1f years\n", avgAge);
    }

    public double getAverageSalary() {
        double totalSalary = 0;
        for (int i = 0; i < forms.length; i++) {
            totalSalary += forms[i].getSalary();
        }
        return totalSalary / forms.length;
    }

    public void printAverageSalary() {
        System.out.printf("Average salary: %.2f\n", getAverageSalary());
    }

    public void printHighEarners() {
        double threshold = getAverageSalary() * 1.10;
        System.out.println("People earning 10% more than average:");
        for (int i = 0; i < forms.length; i++) {
            if (forms[i].getSalary() > threshold) {
                System.out.println("- " + forms[i].getName());
            }
        }
    }

    public void printTop3Hobbies() {
        System.out.println("Top 3 most popular hobbies:");
        String[] uHobbies = new String[forms.length];
        int[] counts = new int[forms.length];
        int uCount = 0;

        for (int i = 0; i < forms.length; i++) {
            String curr = forms[i].getHobby();
            boolean found = false;
            for (int j = 0; j < uCount; j++) {
                if (uHobbies[j].equals(curr)) {
                    counts[j]++;
                    found = true;
                    break;
                }
            }
            if (!found) {
                uHobbies[uCount] = curr;
                counts[uCount] = 1;
                uCount++;
            }
        }

        for (int i = 0; i < uCount - 1; i++) {
            for (int j = 0; j < uCount - i - 1; j++) {
                if (counts[j] < counts[j + 1]) {
                    int tempC = counts[j]; counts[j] = counts[j + 1]; counts[j + 1] = tempC;
                    String tempH = uHobbies[j]; uHobbies[j] = uHobbies[j + 1]; uHobbies[j + 1] = tempH;
                }
            }
        }

        int limit = Math.min(3, uCount);
        for (int i = 0; i < limit; i++) {
            System.out.println("- " + uHobbies[i] + " (" + counts[i] + " people)");
        }
    }

    public void printMarriedCount() {
        int count = 0;
        for (int i = 0; i < forms.length; i++) {
            if (forms[i].isMarried()) count++;
        }
        System.out.println("Total married people: " + count);
    }

    public void printSortedByAge() {
        System.out.println("Forms sorted by age (youngest first):");
        Form[] copy = cloneArray();
        for (int i = 0; i < copy.length - 1; i++) {
            for (int j = 0; j < copy.length - i - 1; j++) {
                if (copy[j].getBirthYear() < copy[j + 1].getBirthYear()) {
                    Form temp = copy[j]; copy[j] = copy[j + 1]; copy[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < copy.length; i++) copy[i].aboutMyself();
    }

    public void printSortedByName() {
        System.out.println("Forms sorted by name:");
        Form[] copy = cloneArray();
        for (int i = 0; i < copy.length - 1; i++) {
            for (int j = 0; j < copy.length - i - 1; j++) {
                if (copy[j].getName().compareTo(copy[j + 1].getName()) > 0) {
                    Form temp = copy[j]; copy[j] = copy[j + 1]; copy[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < copy.length; i++) copy[i].aboutMyself();
    }

    private Form[] cloneArray() {
        Form[] copy = new Form[forms.length];
        for (int i = 0; i < forms.length; i++) copy[i] = forms[i];
        return copy;
    }
}