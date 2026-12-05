# Resend para correos de pedidos de demostración

El backend envía una factura informativa no fiscal al email indicado cuando la simulación del pago se aprueba. No se realiza ningún cobro y los datos de tarjeta nunca se envían al backend.

Para habilitar el envío local, configura una clave de Resend y una dirección remitente verificada en tu cuenta. En PowerShell, antes de iniciar el backend:

```powershell
$env:RESEND_API_KEY = "re_xxxxxxxxx"
$env:RESEND_FROM = "Taller Brisa <pedidos@tu-dominio-verificado>"
.\backend\mvnw.cmd -f backend\pom.xml spring-boot:run
```

No guardes la clave en el repositorio ni la incluyas en el frontend. Si falta la configuración o Resend rechaza el mensaje, el checkout muestra el error y conserva el carrito.

Este endpoint está pensado para la demostración del portfolio. Antes de exponerlo públicamente, añade protección contra abuso y confirma los pedidos desde un proveedor de pagos verificado en el servidor; la aprobación actual ocurre solo en el frontend y no es una prueba de pago.
