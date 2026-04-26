public abstract class FoodBusiness {

    public final void orderFood() {
        showFoodAvailability();
        receiveOrder();
        if(orderNeedsValidation()) {
            validateOrder();
        }
        receivePayment();
        sendDelivery();
    }

    protected abstract void validateOrder();

    private boolean orderNeedsValidation() {
        return true;
    }

    protected abstract void sendDelivery();

    protected abstract void receivePayment();

    protected abstract void receiveOrder();

    protected abstract void showFoodAvailability();
}
