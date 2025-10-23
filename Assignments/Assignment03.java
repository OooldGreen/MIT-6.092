class BostonMarathon {
    public static void findPerformer(String[] names, int[] timeArrays) {
        String bestPerformer = "";
        String secondPerformer = "";
        int bestTime = 0;
        int secondTime = 0;

        for(int i = 0; i < timeArrays.length; i++ ) {
            if (timeArrays[i] > bestTime) {
                bestPerformer = names[i];
                bestTime = timeArrays[i];
            }
            
        }
        for(int i = 0; i < timeArrays.length; i++ ) {
            if (timeArrays[i] > secondTime && timeArrays[i] < bestTime) {
                secondPerformer = names[i];
                secondTime = timeArrays[i];
            }
        }

        System.out.println("The best performer is " + bestPerformer + ". Her/His score is " + bestTime);

        System.out.println("The second best performer is " + secondPerformer + ". Her/His score is " + secondTime);
    }

    public static void main (String[] arguments) {
        String[] names = {
            "Elena", "Thomas", "Hamilton", "Suzie", "Phil", "Matt", "Alex",
            "Emma", "John", "James", "Jane", "Emily", "Daniel", "Neda",
            "Aaron", "Kate"
        };
        int[] times = {
            341, 273, 278, 329, 445, 402, 388, 275, 243, 334, 412, 393, 299,
            343, 317, 265
        };
        // for (int i = 0; i < names.length; i++) {
        //     System.out.println(names[i] + ": " + times[i]);
        // }
        findPerformer(names, times);
    } 
}