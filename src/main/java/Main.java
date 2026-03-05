import static spark.Spark.*;

public class Main {
    public static void main(String[] args) {
        // Render provides a port via environment variable
        String portStr = System.getenv("PORT");
        port(portStr != null ? Integer.parseInt(portStr) : 8080);

        get("/calculate", (req, res) -> {
            try {
                double a = Double.parseDouble(req.queryParams("a"));
                double b = Double.parseDouble(req.queryParams("b"));
                String op = req.queryParams("op");
                double result = 0;

                switch (op) {
                    case "add": result = a + b; break;
                    case "sub": result = a - b; break;
                    case "mul": result = a * b; break;
                    case "div": 
                        if (b == 0) return "Error: Division by zero";
                        result = a / b; 
                        break;
                    default: return "Invalid Operator! Use add, sub, mul, or div.";
                }

                return "Result: " + result;
            } catch (Exception e) {
                return "Usage: /calculate?a=10&b=5&op=add";
            }
        });

        get("/", (req, res) -> "Calculator is Online! Use /calculate?a=10&b=5&op=add");
    }
}