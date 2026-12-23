package com.example.input;

/** members of enums, records and interfaces, and abstract methods ( which have no body, and so no control flow )
 *
 */
public class EnumRecordInterface {

    // gv-style: { @import "JavaToGraphviz.css"; }

    public enum CarlSaganMeasurement {
        HUNDRED_BILLION,
        BILLIONS_AND_BILLIONS,
        TEN_BILLION_TRILLION,
        A_LONELY_SPECK_IN_THE_GREAT_ENVELOPING_COSMIC_DARK;

        public boolean isLonely() {
            // gv: start of method
            switch (this) {
                case A_LONELY_SPECK_IN_THE_GREAT_ENVELOPING_COSMIC_DARK:
                    return true;
                default:
                    return false;
            }
        }

        public static CarlSaganMeasurement fromName(String name) {
            // gv: start of method
            for (CarlSaganMeasurement m : values()) {
                if (m.name().equalsIgnoreCase(name)) {
                    return m;
                }
            }
            return null;
        }
    }

    public record WindmillsOfYourMind(int roundLikeACircleInASpiral, int likeAWheelWithinAWheel) {
        public WindmillsOfYourMind {
            // gv: start of compact constructor
            if (likeAWheelWithinAWheel > roundLikeACircleInASpiral) {
                throw new IllegalArgumentException("a wheel can't be bigger than the wheel it's within");
            }
        }

        public int spin() {
            // gv: start of method
            return roundLikeACircleInASpiral - likeAWheelWithinAWheel;
        }
    }

    public interface Janus {
        String thePast = "behind";
        String theFuture = "ahead";

        String lookBothWays();

        default String describe() {
            // gv: start of method
            return thePast + " and " + theFuture + ": " + lookBothWays();
        }
    }

    public abstract static class Base {
        abstract void run();

        void runTwice() {
            // gv: start of method
            run();
            run();
        }
    }

}
