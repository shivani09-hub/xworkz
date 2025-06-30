public class HospitalDoctors {
    public static void main(String[] args) {
        String[] doctors = {
            "Dr. Aarti Sharma", 
            "Dr. Ramesh Patel", 
            "Dr. Sneha Iyer", 
            "Dr. Anil Mehra", 
            "Dr. Priya Desai",
            "Dr. Vishal Gupta", 
            "Dr. Kavita Menon", 
            "Dr. Rajeev Khanna", 
            "Dr. Meenakshi Rao", 
            "Dr. Nikhil Jain"
        };

        System.out.println("Total number of doctors in hospital: " + doctors.length);
        System.out.println("\nList of Doctors:");

        for (String doctor : doctors) {
            System.out.println(doctor);
        }
    }
}
