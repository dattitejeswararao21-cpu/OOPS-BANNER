public class OOPSBannerUC4 {

    public static void main(String[] args) {

        // Store all banner rows inside a String array
        String[] banner = {

                String.join("", " *****  ", " *****  ", " *****  ", " *****  "),
                String.join("", " *   *  ", " *   *  ", " *   *  ", " *      "),
                String.join("", " *   *  ", " *   *  ", " *   *  ", " *****  "),
                String.join("", " *   *  ", " *   *  ", " *   *  ", "     *  "),
                String.join("", " *****  ", " *****  ", " *****  ", " *****  ")

        };

        // Enhanced for-loop to print banner
        for (String row : banner) {
            System.out.println(row);
        }
    }
}