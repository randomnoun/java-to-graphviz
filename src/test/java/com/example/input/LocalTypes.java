package com.example.input;

/** classes, records, enums and interfaces that are declared inside a method body
 *
 * <p>Declaring a type doesn't do anything at runtime, so control flow passes straight through
 * the declaration. The members of the type are drawn underneath it.
 *
 * <p>These are all local types, for local people. There's nothing for you here.
 */
public class LocalTypes {

    // gv-style: { @import "JavaToGraphviz.css"; }

    // this is a local shop
    public void testLocalShop() {
        // gv: start of method
        System.out.println("hello ? anybody there ?");
        class LocalShop {
            int localPeople;
            void admit() {
                localPeople++;
            }
            int customers() {
                return localPeople;
            }
        }
        LocalShop shop = new LocalShop();
        shop.admit();
        System.out.println(shop.customers());
    }

    // for local people. local records, enums and interfaces are available from java 16
    public void testLocalPeople() {
        // gv: start of method
        record LocalPerson(String name, boolean isLocal) {
            boolean isWelcome() {
                return isLocal;
            }
        }
        enum Greeting {
            LOCAL_SHOP_FOR_LOCAL_PEOPLE,
            THERE_IS_NOTHING_FOR_YOU_HERE;
            boolean isFriendly() {
                return this == LOCAL_SHOP_FOR_LOCAL_PEOPLE;
            }
        }
        interface Shopkeeper {
            String greet(String name);
            default String greetStranger() {
                return greet("you");
            }
        }
        LocalPerson tubbs = new LocalPerson("Tubbs", true);
        LocalPerson stranger = new LocalPerson("you", false);
        System.out.println(tubbs.isWelcome() + " " + stranger.isWelcome() + " " + Greeting.THERE_IS_NOTHING_FOR_YOU_HERE.isFriendly());
    }

}
