public class Tour {
    private class Node {
        private Point p;
        private Node next;
    }

    private Node start;

    public Tour() {
        start = new Node();
    }

    public Tour(Point a, Point b, Point c, Point d) {
        start = new Node();
        Node b1 = new Node();
        Node c1 = new Node();
        Node d1 = new Node();
        start.p = a;
        b1.p = b;
        c1.p = c;
        d1.p = d;
        start.next = b1;
        b1.next = c1;
        c1.next = d1;
        d1.next = start;
    }

    public int size() {
        if (start.p == null) {
            return 0;
        }
        else {
            int counter = 0;
            Node current = start;
            do {
                current = current.next;
                counter += 1;
            } while (!current.equals(start));
            return counter;
        }
    }

    public double length() {
        if (start.p == null) {
            return 0.0;
        }
        else {
            double distance = 0.0;
            Node current = start;
            do {
                distance += current.p.distanceTo(current.next.p);
                current = current.next;
            } while (!current.equals(start));

            return distance;
        }

    }

    public String toString() {
        if (start.p == null) {
            return "";
        }
        else {
            Node current = start;
            StringBuilder str = new StringBuilder();
            do {
                str.append(current.p.toString() + "\n");
                current = current.next;
            } while (!current.equals(start));
            return str.toString();
        }
    }

    public void draw() {
        if (start.p != null && start.next != null) {
            Node current = start;
            do {
                current.p.drawTo(current.next.p);
                current = current.next;
            } while (!current.equals(start));
        }
    }

    public void insertNearest(Point p) {
        if (start.p == null) {
            start.p = p;
            start.next = start;
            return;
        }

        Node current = start;
        Node closestNode = start;
        double minDistance = Double.POSITIVE_INFINITY;

        do {
            double d = current.p.distanceTo(p);
            if (d < minDistance) {
                minDistance = d;
                closestNode = current;
            }
            current = current.next;
        } while (current != start);

        Node newNode = new Node();
        newNode.p = p;
        newNode.next = closestNode.next;
        closestNode.next = newNode;
    }

    public void insertSmallest(Point p) {
        if (start.p == null) {
            start.p = p;
            start.next = start;
            return;
        }

        Node current = start;
        Node bestNode = start;
        double minIncrease = Double.POSITIVE_INFINITY;

        do {
            double currentIncrease = current.p.distanceTo(p)
                    + p.distanceTo(current.next.p)
                    - current.p.distanceTo(current.next.p);

            if (currentIncrease < minIncrease) {
                minIncrease = currentIncrease;
                bestNode = current;
            }
            current = current.next;
        } while (current != start);

        Node newNode = new Node();
        newNode.p = p;
        newNode.next = bestNode.next;
        bestNode.next = newNode;
    }

    public static void main(String[] args) {
        // define 4 points, corners of a square
        Point a = new Point(1.0, 1.0);
        Point b = new Point(1.0, 4.0);
        Point c = new Point(4.0, 4.0);
        Point d = new Point(4.0, 1.0);

        Tour squareTour = new Tour(a, b, c, d);

        int size = squareTour.size();
        StdOut.println("# of points = " + size);

        double length = squareTour.length();
        StdOut.println("Tour length = " + length);

        StdOut.println(squareTour);

        StdDraw.setXscale(0, 6);
        StdDraw.setYscale(0, 6);

        Point e = new Point(5.0, 6.0);
        squareTour.insertNearest(e);
        squareTour.insertSmallest(e);
        squareTour.draw();


    }
}