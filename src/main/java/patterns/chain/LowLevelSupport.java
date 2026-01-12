package patterns.chain;

public class LowLevelSupport extends Handler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getLevel() == SupportRequest.Level.LOW;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println(
                "Запрос обработан поддержкой низкого уровня: " +
                        request.getMessage()
        );
    }
}