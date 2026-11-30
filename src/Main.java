import java.io.*;

void main() {
    double etudeHours;
    double otmHours;
    double choreoHours;
    double otherHours;

    // Read hours from file
    try (BufferedReader br = new BufferedReader(new FileReader("hours.txt"))) {
        etudeHours = Double.parseDouble(br.readLine());
        otmHours = Double.parseDouble(br.readLine());
        choreoHours = Double.parseDouble(br.readLine());
        otherHours = Double.parseDouble(br.readLine());
    } catch (IOException e) {
        // If the file doesn't exist, initialize all hours to 0
        etudeHours = 0.0;
        otmHours = 0.0;
        choreoHours = 0.0;
        otherHours = 0.0;
    }

    // TODO:
    // handle invalid category decisions
    // handle invalid Y/N inputs

    String response;
    do {
        IO.println("Add hours, view hours, or exit program?");
        response = IO.readln("[1 - Add/2 - View/3 - Exit]\n");
        if (response.equals("1")) {
            IO.println("Choose a category:");
            switch (IO.readln("[1 - Etudes/2 - OTM/3 - Choreography/4 - Other]\n")) {
                case "1" -> etudeHours += Double.parseDouble(IO.readln("How many hours?\n"));
                case "2" -> otmHours += Double.parseDouble(IO.readln("How many hours?\n"));
                case "3" -> choreoHours += Double.parseDouble(IO.readln("How many hours?\n"));
                case "4" -> otherHours += Double.parseDouble(IO.readln("How many hours?\n"));
            }
        } else if (response.equals("2")) {
            IO.println("Etudes: " + etudeHours + " hours");
            IO.println("OTM: " + otmHours + " hours");
            IO.println("Choreography: " + choreoHours + " hours");
            IO.println("Other: " + otherHours + " hours");
            IO.println("Overall: " + (etudeHours + otmHours + choreoHours + otherHours) + " hours");
        } else if (response.equals("3")) {
            IO.println("Final hours:");
        }
    } while (!response.equals("3"));

    // Print total hours one more time before saving to file
    IO.println("Etudes: " + etudeHours + " hours");
    IO.println("OTM: " + otmHours + " hours");
    IO.println("Choreography: " + choreoHours + " hours");
    IO.println("Other: " + otherHours + " hours");
    IO.println("Overall: " + (etudeHours + otmHours + choreoHours + otherHours) + " hours");

    // Save hours to file
    try (BufferedWriter bw = new BufferedWriter(new FileWriter("hours.txt"))) {
        bw.write(String.valueOf(etudeHours));
        bw.newLine();
        bw.write(String.valueOf(otmHours));
        bw.newLine();
        bw.write(String.valueOf(choreoHours));
        bw.newLine();
        bw.write(String.valueOf(otherHours));
    } catch (IOException e) {
        IO.println("Could not find/create hours.txt");
    }
}