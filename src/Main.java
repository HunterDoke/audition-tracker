import java.io.*;

void main() {
    double etudeHours;
    double otmHours;
    double choreoHours;
    double otherHours;

    try (BufferedReader br = new BufferedReader(new FileReader("hours.txt"))) {
        etudeHours = Double.parseDouble(br.readLine());
        otmHours = Double.parseDouble(br.readLine());
        choreoHours = Double.parseDouble(br.readLine());
        otherHours = Double.parseDouble(br.readLine());
    } catch (IOException e) {
        etudeHours = 0.0;
        otmHours = 0.0;
        choreoHours = 0.0;
        otherHours = 0.0;
    }

    while (true) {
        IO.println("Choose a category:");
        switch (IO.readln("[1 - Etudes/2 - OTM/3 - Choreography/4 - Other]\n")) {
            case "1" -> etudeHours += Double.parseDouble(IO.readln("How many hours?\n"));
            case "2" -> otmHours += Double.parseDouble(IO.readln("How many hours?\n"));
            case "3" -> choreoHours += Double.parseDouble(IO.readln("How many hours?\n"));
            case "4" -> otherHours += Double.parseDouble(IO.readln("How many hours?\n"));
        }
        IO.println("Done?");
        if (IO.readln("[Y/N]\n").equals("Y")) {
            break;
        }
    }

    IO.println("Etudes: " + etudeHours + " hours");
    IO.println("OTM: " + otmHours + " hours");
    IO.println("Choreography: " + choreoHours + " hours");
    IO.println("Other: " + otherHours + " hours");
    IO.println("Overall: " + (etudeHours + otmHours + choreoHours + otherHours) + " hours");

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