void main() {
    double etudeHours = 0.0;
    double otmHours = 0.0;
    double choreoHours = 0.0;
    double otherHours = 0.0;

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
}