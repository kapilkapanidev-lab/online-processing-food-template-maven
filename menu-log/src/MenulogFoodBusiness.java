public class MenulogFoodBusiness extends FoodBusiness {
    @Override
    protected void validateOrder() {
        System.out.println("MENULOG Validate Order");
    }

    @Override
    protected void sendDelivery() {
        System.out.println("MENULOG send delivery");
    }

    @Override
    protected void receivePayment() {
        System.out.println("MENULOG receive payment");
    }

    @Override
    protected void receiveOrder() {
        System.out.println("MENULOG receive order");
    }

    @Override
    protected void showFoodAvailability() {
        System.out.println("MENULOG show food availability");
    }
}
