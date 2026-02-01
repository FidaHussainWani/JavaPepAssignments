class Main {

    static void validateSem(int sem) throws Exception {
        if (sem > 0 && sem <= 8) {
            System.out.println("Okay");
        } else {
            throw new Exception("Invalid Semester");
        }
    }

    public static void main(String[] args) {
        int sem = 9;

        try {
            validateSem(sem);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
