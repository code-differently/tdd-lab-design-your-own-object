package object.coreyscott;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GymMembershipTest {


        @Test
        void constructorSetsFieldsCorrectly() {


            GymMembership membership =
                    new GymMembership("Bruce Banner", "ID10311621", "Platinum", true, 6);

            assertEquals("Bruce Banner", membership.getMemberName());
            assertEquals("ID10311621", membership.getMembershipId());
            assertEquals("Platinum", membership.getMembershipType());
            //assertTrue(membership.isActive());
            assertEquals(6, membership.getMonthsRemaining());
        }

        @Test
        void constructorThrowsExceptionForInvalidName() {


            assertThrows(IllegalArgumentException.class,
                    () -> new GymMembership("", "ID10311621", "Platinum", true, 6));
        }

        @Test
        void setMemberNameUpdatesName() {

            // Arrange
            GymMembership membership =
                    new GymMembership("Bruce Banner", "ID10311621", "Platinum", true, 6);

            // Act
            membership.setMemberName("u");

            // Assert
            assertEquals("u", membership.getMemberName());
        }

        @Test
        void setMonthsRemainingThrowsExceptionWhenNegative() {

            // Arrange
            GymMembership membership =
                    new GymMembership("Corey Scott", "ID10311621", "Platinum", true, 6);

            // Act / Assert
            assertThrows(IllegalArgumentException.class,
                    () -> membership.setMonthsRemaining(-1));
        }

        @Test
        void cancelMembershipSetsActiveToFalse() {

            // Arrange
            GymMembership membership =
                    new GymMembership("Bruce Banner", "ID10311621", "Platinum", true, 6);

            // Act
            membership.cancelMembership();

            // Assert
            assertFalse(membership.isActive());
        }

        @Test
        void renewMembershipAddsMonthsAndActivatesAccount() {

            // Arrange
            GymMembership membership =
                    new GymMembership("Bruce Banner", "ID10311621", "Platinum", false, 2);

            // Act
            membership.renewMembership(3);

            // Assert
            assertEquals(5, membership.getMonthsRemaining());
            assertTrue(membership.isActive());
        }

        @Test
        void renewMembershipThrowsExceptionWhenMonthsInvalid() {

            // Arrange
            GymMembership membership =
                    new GymMembership("Bruce Banner", "ID10311621", "Platinum", true, 6);

            // Act / Assert
            assertThrows(IllegalArgumentException.class,
                    () -> membership.renewMembership(0));
        }
    }


