public class Entity0 extends Entity {
    // Principle data structure
    protected int[][] distanceTable = new int[NetworkSimulator.NUMENTITIES][NetworkSimulator.NUMENTITIES];

    final int self = 0; // whoami

    public Entity0() {
        // Init private copy of cost for entity
        // cost[0][0] = 0;
        // cost[0][1] = 1;
        // cost[0][2] = 3;
        // cost[0][3] = 7;
        for (int i = 0; i < NetworkSimulator.NUMENTITIES; ++i) {
            for (int j = 0; j < NetworkSimulator.NUMENTITIES; j++) {
                if (i == self) {
                    distanceTable[i][j] = NetworkSimulator.cost[i][j];
                } else if (i == j) {
                    distanceTable[i][j] = 0;
                } else {
                    distanceTable[i][j] = 999;
                }
            }
        }
        this.printDT();
        for (int i = 0; i < distanceTable[self].length; ++i) {
            if (self != i && distanceTable[self][i] != 999) {
                Packet p = new Packet(self, i, distanceTable[self]);
                NetworkSimulator.toLayer2(p);
            }
        }
    }

    // Handle updates when a packet is received. Students will need to call
    // NetworkSimulator.toLayer2() with new packets based upon what they
    // send to update. Be careful to construct the source and destination of
    // the packet correctly. Read the warning in NetworkSimulator.java for more
    // details.
    public void update(Packet p) {
        System.out.println("___________________________________________");
        System.out.println("The beginning of update() in node " + self);
        System.out.println("___________________________________________");
        this.printDT();
        boolean isChanged = false;
        // still saying no change
        // something off
        if (distanceTable[self][p.getSource()] != 999 // jic toLayer2 sends packet it shouldn't (and doesn't)
                && distanceTable[self][p.getSource()] < p.getMincost(p.getDest())) { // this is never true
            for (int i = 0; i < distanceTable[self].length; ++i) {
                if (i != self
                        && distanceTable[self][i] > distanceTable[self][p.getSource()] + p.getMincost(p.getSource())) {
                    distanceTable[self][i] = distanceTable[self][p.getSource()] + p.getMincost(p.getSource());
                    isChanged = true;
                }
            }

            if (isChanged) {
                for (int j = 0; j < distanceTable[self].length; ++j) { // the real work to check if a distance should be
                                                                       // updated should be here
                    if (j != self && distanceTable[self][j] != 999) { // if node 2 sends node 1 a packet and the total
                                                                      // sum
                                                                      // of node 2 + some other node is less than self
                                                                      // for
                                                                      // that same node, then update self to be the
                                                                      // total
                                                                      // distance,
                                                                      // for instance
                        // update neighbors with new updated cost table
                        Packet update_p = new Packet(self, j, distanceTable[j]);
                        NetworkSimulator.toLayer2(update_p);
                    }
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
        System.out.println(" D0 |  0  1   2   3");
        System.out.println("----+------------");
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
