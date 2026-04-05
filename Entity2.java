public class Entity2 extends Entity {
    int[][] distanceTable = new int[NetworkSimulator.NUMENTITIES][NetworkSimulator.NUMENTITIES];
    final int self = 2;
    private java.util.HashSet<Integer> neighbors = new java.util.HashSet<>();

    public Entity2() {
        // cost[2][0] = 3;
        // cost[2][1] = 1;
        // cost[2][2] = 0;
        // cost[2][3] = 2;
        for (int i = 0; i < NetworkSimulator.NUMENTITIES; ++i) {
            for (int j = 0; j < NetworkSimulator.NUMENTITIES; j++) {
                if (i == self) {
                    distanceTable[i][j] = NetworkSimulator.cost[i][j];
                    if (distanceTable[i][j] != 0 && distanceTable[i][j] != 999) {
                        neighbors.add(j);
                    }
                } else if (i == j) {
                    distanceTable[i][j] = 0;
                } else {
                    distanceTable[i][j] = 999;
                }
            }
        }
        System.out.println("neighbors node " + self + ": " + neighbors.toString());
        System.out.println("neighbors: " + neighbors.toString());
        this.printDT();
        for (int neighbor : neighbors) {
            Packet p = new Packet(self, neighbor, distanceTable[self]);
            NetworkSimulator.toLayer2(p);
        }
    }
    // Handle updates when a packet is received. Students will need to call
    // NetworkSimulator.toLayer2() with new packets based upon what they
    // send to update. Be careful to construct the source and destination of
    // the packet correctly. Read the warning in NetworkSimulator.java for more
    // details.
    public void update(Packet p) {
        this.printDT();
        System.out.println("___________________________________________");
        System.out.println("The beginning of update() in node " + self);
        System.out.println("___________________________________________");
        boolean isChanged = false;
        if (self == p.getDest()) {
            for (int i = 0; i < distanceTable[self].length; ++i) {
                if (distanceTable[self][i] > distanceTable[self][p.getSource()] + p.getMincost(i)) {
                    distanceTable[self][i] = distanceTable[self][p.getSource()] + p.getMincost(i);
                    isChanged = true;
                }
                distanceTable[p.getSource()][i] = p.getMincost(i);
            }
            if (isChanged) {
                for (int neighbor : neighbors) {
                    // update neighbors with new updated min cost table
                    Packet update_p = new Packet(self, neighbor, distanceTable[self]);
                    NetworkSimulator.toLayer2(update_p);
                }
            }
        }
        this.printDT();
        if (isChanged) {
            System.out.println("Distance vector updated!");
        } else {
            System.out.println("No change!");
        }
        System.out.println("___________________________________________");
        System.out.println("The end of update() in node " + self);
        System.out.println("___________________________________________");
    }

    public void linkCostChangeHandler(int whichLink, int newCost) {
    }

    public void printDT() {
        System.out.println();
        System.out.println("           via");
        System.out.println(" D2 |  0   1   2   3");
        System.out.println("----+-----------------");
        for (int i = 0; i < NetworkSimulator.NUMENTITIES; i++) {
            System.out.print("   " + i + "|");
            for (int j = 0; j < NetworkSimulator.NUMENTITIES; j++) {
                if (distanceTable[i][j] < 10) {
                    System.out.print("   ");
                } else if (distanceTable[i][j] < 100) {
                    System.out.print("  ");
                } else {
                    System.out.print(" ");
                }

                System.out.print(distanceTable[i][j]);
            }
            System.out.println();
        }
    }
}
