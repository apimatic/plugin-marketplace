# Reference

Every operation of `PayPalServerSdkClient`, the synchronous client, is listed below in two forms. The method named after the operation returns the response and throws on an error status. Its `…AsResult` sibling returns `ApiResult<T, E>` instead, holding the status code, the headers and either the response or the error, and never throws for an error status. The error is the operation's error type from the spec, `RawError` (the status code and the raw body) when the spec declares none. The exception carries the same error in `getError()`: an operation with an error type throws its own exception, declared beside that type, and any other throws `RawErrorException`. Both derive from `ApiErrorException`, so one `catch` of it takes an error status of any operation. A request that produces no usable response surfaces as `SdkConnectionException` or `SdkTimeoutException`, a body that does not match the documented response type as `ResponseDeserializationException`, and a required credential that is not configured, or one that cannot be applied, as `AuthException`; all of them derive from `SdkException` and name the failed call. The asynchronous client that `client.async()` returns is covered in [async-api-reference.md](async-api-reference.md).

> Source: [PayPalServerSdkClient](src/main/kotlin/com/paypalserversdk/PayPalServerSdkClient.kt)

## Orders

> Source: [Orders](src/main/kotlin/com/paypalserversdk/api/Orders.kt)

<details>
<summary><code>OrderAuthorizeResponse authorizeOrder(AuthorizeOrderRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Authorizes payment for an order. To successfully authorize payment for an order, the buyer must first approve the order or a valid payment_source must be provided in the request. A buyer can approve the order upon being redirected to the rel:approve URL that was returned in the HATEOAS links in the create order response. Note: For error handling and troubleshooting, see Orders v2 errors.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    OrderAuthorizeResponse response = client.orders().authorizeOrder(
            AuthorizeOrderRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type OrderAuthorizeResponse
} catch (AuthorizeOrderException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<OrderAuthorizeResponse, AuthorizeOrderError> result = client.orders()
        .authorizeOrderAsResult(AuthorizeOrderRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<OrderAuthorizeResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<AuthorizeOrderError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[AuthorizeOrderRequest](src/main/kotlin/com/paypalserversdk/requests/AuthorizeOrderRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[OrderAuthorizeResponse](src/main/kotlin/com/paypalserversdk/models/OrderAuthorizeResponse.kt)</code>

**OnError**: <code>[AuthorizeOrderException](src/main/kotlin/com/paypalserversdk/errors/AuthorizeOrderError.kt)</code> holding <code>[AuthorizeOrderError](src/main/kotlin/com/paypalserversdk/errors/AuthorizeOrderError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[OrderAuthorizeResponse](src/main/kotlin/com/paypalserversdk/models/OrderAuthorizeResponse.kt), [AuthorizeOrderError](src/main/kotlin/com/paypalserversdk/errors/AuthorizeOrderError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>Order captureOrder(CaptureOrderRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Captures payment for an order. To successfully capture payment for an order, the buyer must first approve the order or a valid payment_source must be provided in the request. A buyer can approve the order upon being redirected to the rel:approve URL that was returned in the HATEOAS links in the create order response. Note: For error handling and troubleshooting, see Orders v2 errors.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    Order response = client.orders().captureOrder(
            CaptureOrderRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type Order
} catch (CaptureOrderException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, CaptureOrderError> result = client.orders().captureOrderAsResult(
        CaptureOrderRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<Order>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CaptureOrderError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CaptureOrderRequest](src/main/kotlin/com/paypalserversdk/requests/CaptureOrderRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt)</code>

**OnError**: <code>[CaptureOrderException](src/main/kotlin/com/paypalserversdk/errors/CaptureOrderError.kt)</code> holding <code>[CaptureOrderError](src/main/kotlin/com/paypalserversdk/errors/CaptureOrderError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [CaptureOrderError](src/main/kotlin/com/paypalserversdk/errors/CaptureOrderError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>Order confirmOrder(ConfirmOrderOperationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Payer confirms their intent to pay for the the Order with the given payment source.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    Order response = client.orders().confirmOrder(
            ConfirmOrderOperationRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type Order
} catch (ConfirmOrderException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, ConfirmOrderError> result = client.orders().confirmOrderAsResult(
        ConfirmOrderOperationRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<Order>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ConfirmOrderError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ConfirmOrderOperationRequest](src/main/kotlin/com/paypalserversdk/requests/ConfirmOrderOperationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt)</code>

**OnError**: <code>[ConfirmOrderException](src/main/kotlin/com/paypalserversdk/errors/ConfirmOrderError.kt)</code> holding <code>[ConfirmOrderError](src/main/kotlin/com/paypalserversdk/errors/ConfirmOrderError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [ConfirmOrderError](src/main/kotlin/com/paypalserversdk/errors/ConfirmOrderError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>Order createOrder(CreateOrderRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Creates an order. Merchants and partners can add Level 2 and 3 data to payments to reduce risk and payment processing costs. For more information about processing payments, see checkout or multiparty checkout. Note: For error handling and troubleshooting, see Orders v2 errors.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    Order response = client.orders().createOrder(
            CreateOrderRequest.builder()
                    .body(OrderRequest.builder()
                            .intent(CheckoutPaymentIntent.CAPTURE)
                            .purchaseUnits(Arrays.asList(
                                    PurchaseUnitRequest.builder()
                                            .amount(AmountWithBreakdown.builder()
                                                    .currencyCode("some example string")
                                                    .value("some example string")
                                                    .build())
                                            .build()))
                            .build())
                    .build());
    // TODO: Handle 'response' of type Order
} catch (CreateOrderException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, CreateOrderError> result = client.orders().createOrderAsResult(
        CreateOrderRequest.builder()
                .body(OrderRequest.builder()
                        .intent(CheckoutPaymentIntent.CAPTURE)
                        .purchaseUnits(Arrays.asList(
                                PurchaseUnitRequest.builder()
                                        .amount(AmountWithBreakdown.builder()
                                                .currencyCode("some example string")
                                                .value("some example string")
                                                .build())
                                        .build()))
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<Order>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreateOrderError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreateOrderRequest](src/main/kotlin/com/paypalserversdk/requests/CreateOrderRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt)</code>

**OnError**: <code>[CreateOrderException](src/main/kotlin/com/paypalserversdk/errors/CreateOrderError.kt)</code> holding <code>[CreateOrderError](src/main/kotlin/com/paypalserversdk/errors/CreateOrderError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [CreateOrderError](src/main/kotlin/com/paypalserversdk/errors/CreateOrderError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>Order createOrderTracking(CreateOrderTrackingRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Adds tracking information for an Order.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    Order response = client.orders().createOrderTracking(
            CreateOrderTrackingRequest.builder()
                    .id("some example string")
                    .body(OrderTrackerRequest.builder().captureId("some example string").build())
                    .build());
    // TODO: Handle 'response' of type Order
} catch (CreateOrderTrackingException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, CreateOrderTrackingError> result = client.orders().createOrderTrackingAsResult(
        CreateOrderTrackingRequest.builder()
                .id("some example string")
                .body(OrderTrackerRequest.builder().captureId("some example string").build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<Order>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreateOrderTrackingError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreateOrderTrackingRequest](src/main/kotlin/com/paypalserversdk/requests/CreateOrderTrackingRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt)</code>

**OnError**: <code>[CreateOrderTrackingException](src/main/kotlin/com/paypalserversdk/errors/CreateOrderTrackingError.kt)</code> holding <code>[CreateOrderTrackingError](src/main/kotlin/com/paypalserversdk/errors/CreateOrderTrackingError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [CreateOrderTrackingError](src/main/kotlin/com/paypalserversdk/errors/CreateOrderTrackingError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>Order getOrder(GetOrderRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Shows details for an order, by ID. Note: For error handling and troubleshooting, see Orders v2 errors.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    Order response = client.orders().getOrder(
            GetOrderRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type Order
} catch (GetOrderException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, GetOrderError> result = client.orders().getOrderAsResult(
        GetOrderRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<Order>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetOrderError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetOrderRequest](src/main/kotlin/com/paypalserversdk/requests/GetOrderRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt)</code>

**OnError**: <code>[GetOrderException](src/main/kotlin/com/paypalserversdk/errors/GetOrderError.kt)</code> holding <code>[GetOrderError](src/main/kotlin/com/paypalserversdk/errors/GetOrderError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [GetOrderError](src/main/kotlin/com/paypalserversdk/errors/GetOrderError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void patchOrder(PatchOrderRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Updates an order with a `CREATED` or `APPROVED` status. You cannot update an order with the `COMPLETED` status.<br/><br/>To make an update, you must provide a `reference_id`. If you omit this value with an order that contains only one purchase unit, PayPal sets the value to `default` which enables you to use the path: <code>\"/purchase_units/@reference_id=='default'/{attribute-or-object}\"</code>. Merchants and partners can add Level 2 and 3 data to payments to reduce risk and payment processing costs. For more information about processing payments, see <a href="https://developer.paypal.com/docs/checkout/advanced/processing/">checkout</a> or <a href="https://developer.paypal.com/docs/multiparty/checkout/advanced/processing/">multiparty checkout</a>.<blockquote><strong>Note:</strong> For error handling and troubleshooting, see <a href="https://developer.paypal.com/api/rest/reference/orders/v2/errors/#patch-order">Orders v2 errors</a>.</blockquote>Patchable attributes or objects:<br/><br/><table><thead><th>Attribute</th><th>Op</th><th>Notes</th></thead><tbody><tr><td><code>intent</code></td><td>replace</td><td></td></tr><tr><td><code>payer</code></td><td>replace, add</td><td>Using replace op for <code>payer</code> will replace the whole <code>payer</code> object with the value sent in request.</td></tr><tr><td><code>purchase_units</code></td><td>replace, add</td><td></td></tr><tr><td><code>purchase_units[].custom_id</code></td><td>replace, add, remove</td><td></td></tr><tr><td><code>purchase_units[].description</code></td><td>replace, add, remove</td><td></td></tr><tr><td><code>purchase_units[].payee.email</code></td><td>replace</td><td></td></tr><tr><td><code>purchase_units[].shipping.name</code></td><td>replace, add</td><td></td></tr><tr><td><code>purchase_units[].shipping.email_address</code></td><td>replace, add</td><td></td></tr><tr><td><code>purchase_units[].shipping.phone_number</code></td><td>replace, add</td><td></td></tr><tr><td><code>purchase_units[].shipping.options</code></td><td>replace, add</td><td></td></tr><tr><td><code>purchase_units[].shipping.address</code></td><td>replace, add</td><td></td></tr><tr><td><code>purchase_units[].shipping.type</code></td><td>replace, add</td><td></td></tr><tr><td><code>purchase_units[].soft_descriptor</code></td><td>replace, remove</td><td></td></tr><tr><td><code>purchase_units[].amount</code></td><td>replace</td><td></td></tr><tr><td><code>purchase_units[].items</code></td><td>replace, add, remove</td><td></td></tr><tr><td><code>purchase_units[].invoice_id</code></td><td>replace, add, remove</td><td></td></tr><tr><td><code>purchase_units[].payment_instruction</code></td><td>replace</td><td></td></tr><tr><td><code>purchase_units[].payment_instruction.disbursement_mode</code></td><td>replace</td><td>By default, <code>disbursement_mode</code> is <code>INSTANT</code>.</td></tr><tr><td><code>purchase_units[].payment_instruction.payee_receivable_fx_rate_id</code></td><td>replace, add, remove</td><td></td></tr><tr><td><code>purchase_units[].payment_instruction.platform_fees</code></td><td>replace, add, remove</td><td></td></tr><tr><td><code>purchase_units[].supplementary_data.airline</code></td><td>replace, add, remove</td><td></td></tr><tr><td><code>purchase_units[].supplementary_data.card</code></td><td>replace, add, remove</td><td></td></tr><tr><td><code>application_context.client_configuration</code></td><td>replace, add</td><td></td></tr></tbody></table>

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.orders().patchOrder(PatchOrderRequest.builder().id("some example string").build());
} catch (PatchOrderException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, PatchOrderError> result = client.orders().patchOrderAsResult(
        PatchOrderRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<PatchOrderError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[PatchOrderRequest](src/main/kotlin/com/paypalserversdk/requests/PatchOrderRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[PatchOrderException](src/main/kotlin/com/paypalserversdk/errors/PatchOrderError.kt)</code> holding <code>[PatchOrderError](src/main/kotlin/com/paypalserversdk/errors/PatchOrderError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [PatchOrderError](src/main/kotlin/com/paypalserversdk/errors/PatchOrderError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void updateOrderTracking(UpdateOrderTrackingRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Updates or cancels the tracking information for a PayPal order, by ID. Updatable attributes or objects: Attribute Op Notes items replace Using replace op for items will replace the entire items object with the value sent in request. notify_payer replace, add status replace Only patching status to CANCELLED is currently supported.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.orders().updateOrderTracking(
            UpdateOrderTrackingRequest.builder()
                    .id("some example string")
                    .trackerId("some example string")
                    .build());
} catch (UpdateOrderTrackingException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, UpdateOrderTrackingError> result = client.orders().updateOrderTrackingAsResult(
        UpdateOrderTrackingRequest.builder()
                .id("some example string")
                .trackerId("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<UpdateOrderTrackingError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[UpdateOrderTrackingRequest](src/main/kotlin/com/paypalserversdk/requests/UpdateOrderTrackingRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[UpdateOrderTrackingException](src/main/kotlin/com/paypalserversdk/errors/UpdateOrderTrackingError.kt)</code> holding <code>[UpdateOrderTrackingError](src/main/kotlin/com/paypalserversdk/errors/UpdateOrderTrackingError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [UpdateOrderTrackingError](src/main/kotlin/com/paypalserversdk/errors/UpdateOrderTrackingError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## Payments

> Source: [Payments](src/main/kotlin/com/paypalserversdk/api/Payments.kt)

<details>
<summary><code>CapturedPayment captureAuthorizedPayment(CaptureAuthorizedPaymentRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Captures an authorized payment, by ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CapturedPayment response = client.payments().captureAuthorizedPayment(
            CaptureAuthorizedPaymentRequest.builder()
                    .authorizationId("some example string")
                    .build());
    // TODO: Handle 'response' of type CapturedPayment
} catch (CaptureAuthorizedPaymentException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CapturedPayment, CaptureAuthorizedPaymentError> result = client.payments()
        .captureAuthorizedPaymentAsResult(CaptureAuthorizedPaymentRequest.builder()
                .authorizationId("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CapturedPayment>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CaptureAuthorizedPaymentError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CaptureAuthorizedPaymentRequest](src/main/kotlin/com/paypalserversdk/requests/CaptureAuthorizedPaymentRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CapturedPayment](src/main/kotlin/com/paypalserversdk/models/CapturedPayment.kt)</code>

**OnError**: <code>[CaptureAuthorizedPaymentException](src/main/kotlin/com/paypalserversdk/errors/CaptureAuthorizedPaymentError.kt)</code> holding <code>[CaptureAuthorizedPaymentError](src/main/kotlin/com/paypalserversdk/errors/CaptureAuthorizedPaymentError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[CapturedPayment](src/main/kotlin/com/paypalserversdk/models/CapturedPayment.kt), [CaptureAuthorizedPaymentError](src/main/kotlin/com/paypalserversdk/errors/CaptureAuthorizedPaymentError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PaymentAuthorization getAuthorizedPayment(GetAuthorizedPaymentRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Shows details for an authorized payment, by ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PaymentAuthorization response = client.payments().getAuthorizedPayment(
            GetAuthorizedPaymentRequest.builder().authorizationId("some example string").build());
    // TODO: Handle 'response' of type PaymentAuthorization
} catch (GetAuthorizedPaymentException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentAuthorization, GetAuthorizedPaymentError> result = client.payments()
        .getAuthorizedPaymentAsResult(GetAuthorizedPaymentRequest.builder()
                .authorizationId("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PaymentAuthorization>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetAuthorizedPaymentError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetAuthorizedPaymentRequest](src/main/kotlin/com/paypalserversdk/requests/GetAuthorizedPaymentRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PaymentAuthorization](src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt)</code>

**OnError**: <code>[GetAuthorizedPaymentException](src/main/kotlin/com/paypalserversdk/errors/GetAuthorizedPaymentError.kt)</code> holding <code>[GetAuthorizedPaymentError](src/main/kotlin/com/paypalserversdk/errors/GetAuthorizedPaymentError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentAuthorization](src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt), [GetAuthorizedPaymentError](src/main/kotlin/com/paypalserversdk/errors/GetAuthorizedPaymentError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CapturedPayment getCapturedPayment(GetCapturedPaymentRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Shows details for a captured payment, by ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CapturedPayment response = client.payments().getCapturedPayment(
            GetCapturedPaymentRequest.builder().captureId("some example string").build());
    // TODO: Handle 'response' of type CapturedPayment
} catch (GetCapturedPaymentException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CapturedPayment, GetCapturedPaymentError> result = client.payments()
        .getCapturedPaymentAsResult(GetCapturedPaymentRequest.builder()
                .captureId("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CapturedPayment>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetCapturedPaymentError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetCapturedPaymentRequest](src/main/kotlin/com/paypalserversdk/requests/GetCapturedPaymentRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CapturedPayment](src/main/kotlin/com/paypalserversdk/models/CapturedPayment.kt)</code>

**OnError**: <code>[GetCapturedPaymentException](src/main/kotlin/com/paypalserversdk/errors/GetCapturedPaymentError.kt)</code> holding <code>[GetCapturedPaymentError](src/main/kotlin/com/paypalserversdk/errors/GetCapturedPaymentError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[CapturedPayment](src/main/kotlin/com/paypalserversdk/models/CapturedPayment.kt), [GetCapturedPaymentError](src/main/kotlin/com/paypalserversdk/errors/GetCapturedPaymentError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>Refund getRefund(GetRefundRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Shows details for a refund, by ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    Refund response = client.payments().getRefund(
            GetRefundRequest.builder().refundId("some example string").build());
    // TODO: Handle 'response' of type Refund
} catch (GetRefundException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Refund, GetRefundError> result = client.payments().getRefundAsResult(
        GetRefundRequest.builder().refundId("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<Refund>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetRefundError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetRefundRequest](src/main/kotlin/com/paypalserversdk/requests/GetRefundRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[Refund](src/main/kotlin/com/paypalserversdk/models/Refund.kt)</code>

**OnError**: <code>[GetRefundException](src/main/kotlin/com/paypalserversdk/errors/GetRefundError.kt)</code> holding <code>[GetRefundError](src/main/kotlin/com/paypalserversdk/errors/GetRefundError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Refund](src/main/kotlin/com/paypalserversdk/models/Refund.kt), [GetRefundError](src/main/kotlin/com/paypalserversdk/errors/GetRefundError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PaymentAuthorization reauthorizePayment(ReauthorizePaymentRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Reauthorizes an authorized PayPal account payment, by ID. To ensure that funds are still available, reauthorize a payment after its initial three-day honor period expires. Within the 29-day authorization period, you can issue multiple re-authorizations after the honor period expires. If 30 days have transpired since the date of the original authorization, you must create an authorized payment instead of reauthorizing the original authorized payment. A reauthorized payment itself has a new honor period of three days. You can reauthorize an authorized payment from 4 to 29 days after the 3-day honor period. The allowed amount depends on context and geography, for example in US it is up to 115% of the original authorized amount, not to exceed an increase of $75 USD. Supports only the `amount` request parameter.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PaymentAuthorization response = client.payments().reauthorizePayment(
            ReauthorizePaymentRequest.builder().authorizationId("some example string").build());
    // TODO: Handle 'response' of type PaymentAuthorization
} catch (ReauthorizePaymentException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentAuthorization, ReauthorizePaymentError> result = client.payments()
        .reauthorizePaymentAsResult(ReauthorizePaymentRequest.builder()
                .authorizationId("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PaymentAuthorization>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ReauthorizePaymentError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ReauthorizePaymentRequest](src/main/kotlin/com/paypalserversdk/requests/ReauthorizePaymentRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PaymentAuthorization](src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt)</code>

**OnError**: <code>[ReauthorizePaymentException](src/main/kotlin/com/paypalserversdk/errors/ReauthorizePaymentError.kt)</code> holding <code>[ReauthorizePaymentError](src/main/kotlin/com/paypalserversdk/errors/ReauthorizePaymentError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentAuthorization](src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt), [ReauthorizePaymentError](src/main/kotlin/com/paypalserversdk/errors/ReauthorizePaymentError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>Refund refundCapturedPayment(RefundCapturedPaymentRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Refunds a captured payment, by ID. For a full refund, include an empty payload in the JSON request body. For a partial refund, include an amount object in the JSON request body.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    Refund response = client.payments().refundCapturedPayment(
            RefundCapturedPaymentRequest.builder().captureId("some example string").build());
    // TODO: Handle 'response' of type Refund
} catch (RefundCapturedPaymentException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Refund, RefundCapturedPaymentError> result = client.payments()
        .refundCapturedPaymentAsResult(RefundCapturedPaymentRequest.builder()
                .captureId("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<Refund>
} else {
    // TODO: Handle 'result.getError()' of type Optional<RefundCapturedPaymentError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[RefundCapturedPaymentRequest](src/main/kotlin/com/paypalserversdk/requests/RefundCapturedPaymentRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[Refund](src/main/kotlin/com/paypalserversdk/models/Refund.kt)</code>

**OnError**: <code>[RefundCapturedPaymentException](src/main/kotlin/com/paypalserversdk/errors/RefundCapturedPaymentError.kt)</code> holding <code>[RefundCapturedPaymentError](src/main/kotlin/com/paypalserversdk/errors/RefundCapturedPaymentError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Refund](src/main/kotlin/com/paypalserversdk/models/Refund.kt), [RefundCapturedPaymentError](src/main/kotlin/com/paypalserversdk/errors/RefundCapturedPaymentError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PaymentAuthorization voidPayment(VoidPaymentRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Voids, or cancels, an authorized payment, by ID. You cannot void an authorized payment that has been fully captured.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PaymentAuthorization response = client.payments().voidPayment(
            VoidPaymentRequest.builder().authorizationId("some example string").build());
    // TODO: Handle 'response' of type PaymentAuthorization
} catch (VoidPaymentException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentAuthorization, VoidPaymentError> result = client.payments().voidPaymentAsResult(
        VoidPaymentRequest.builder().authorizationId("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PaymentAuthorization>
} else {
    // TODO: Handle 'result.getError()' of type Optional<VoidPaymentError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[VoidPaymentRequest](src/main/kotlin/com/paypalserversdk/requests/VoidPaymentRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PaymentAuthorization](src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt)</code>

**OnError**: <code>[VoidPaymentException](src/main/kotlin/com/paypalserversdk/errors/VoidPaymentError.kt)</code> holding <code>[VoidPaymentError](src/main/kotlin/com/paypalserversdk/errors/VoidPaymentError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentAuthorization](src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt), [VoidPaymentError](src/main/kotlin/com/paypalserversdk/errors/VoidPaymentError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## Subscriptions

> Source: [Subscriptions](src/main/kotlin/com/paypalserversdk/api/Subscriptions.kt)

<details>
<summary><code>void activateBillingPlan(ActivateBillingPlanRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Activates a plan, by ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.subscriptions().activateBillingPlan(
            ActivateBillingPlanRequest.builder().id("some example string").build());
} catch (ActivateBillingPlanException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, ActivateBillingPlanError> result = client.subscriptions()
        .activateBillingPlanAsResult(ActivateBillingPlanRequest.builder()
                .id("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<ActivateBillingPlanError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ActivateBillingPlanRequest](src/main/kotlin/com/paypalserversdk/requests/ActivateBillingPlanRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[ActivateBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/ActivateBillingPlanError.kt)</code> holding <code>[ActivateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/ActivateBillingPlanError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [ActivateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/ActivateBillingPlanError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void activateSubscription(ActivateSubscriptionOperationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Activates the subscription.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.subscriptions().activateSubscription(
            ActivateSubscriptionOperationRequest.builder().id("some example string").build());
} catch (ActivateSubscriptionException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, ActivateSubscriptionError> result = client.subscriptions()
        .activateSubscriptionAsResult(ActivateSubscriptionOperationRequest.builder()
                .id("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<ActivateSubscriptionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ActivateSubscriptionOperationRequest](src/main/kotlin/com/paypalserversdk/requests/ActivateSubscriptionOperationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[ActivateSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/ActivateSubscriptionError.kt)</code> holding <code>[ActivateSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/ActivateSubscriptionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [ActivateSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/ActivateSubscriptionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void cancelSubscription(CancelSubscriptionOperationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Cancels the subscription.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.subscriptions().cancelSubscription(
            CancelSubscriptionOperationRequest.builder().id("some example string").build());
} catch (CancelSubscriptionException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, CancelSubscriptionError> result = client.subscriptions().cancelSubscriptionAsResult(
        CancelSubscriptionOperationRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<CancelSubscriptionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CancelSubscriptionOperationRequest](src/main/kotlin/com/paypalserversdk/requests/CancelSubscriptionOperationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[CancelSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/CancelSubscriptionError.kt)</code> holding <code>[CancelSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CancelSubscriptionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [CancelSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CancelSubscriptionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SubscriptionTransactionDetails captureSubscription(CaptureSubscriptionOperationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Captures an authorized payment from the subscriber on the subscription.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SubscriptionTransactionDetails response = client.subscriptions().captureSubscription(
            CaptureSubscriptionOperationRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type SubscriptionTransactionDetails
} catch (CaptureSubscriptionException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SubscriptionTransactionDetails, CaptureSubscriptionError> result = client.subscriptions()
        .captureSubscriptionAsResult(CaptureSubscriptionOperationRequest.builder()
                .id("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SubscriptionTransactionDetails>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CaptureSubscriptionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CaptureSubscriptionOperationRequest](src/main/kotlin/com/paypalserversdk/requests/CaptureSubscriptionOperationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SubscriptionTransactionDetails](src/main/kotlin/com/paypalserversdk/models/SubscriptionTransactionDetails.kt)</code>

**OnError**: <code>[CaptureSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/CaptureSubscriptionError.kt)</code> holding <code>[CaptureSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CaptureSubscriptionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SubscriptionTransactionDetails](src/main/kotlin/com/paypalserversdk/models/SubscriptionTransactionDetails.kt), [CaptureSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CaptureSubscriptionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BillingPlan createBillingPlan(CreateBillingPlanRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Creates a plan that defines pricing and billing cycle details for subscriptions.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BillingPlan response = client.subscriptions().createBillingPlan(
            CreateBillingPlanRequest.builder().build());
    // TODO: Handle 'response' of type BillingPlan
} catch (CreateBillingPlanException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BillingPlan, CreateBillingPlanError> result = client.subscriptions()
        .createBillingPlanAsResult(CreateBillingPlanRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BillingPlan>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreateBillingPlanError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreateBillingPlanRequest](src/main/kotlin/com/paypalserversdk/requests/CreateBillingPlanRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BillingPlan](src/main/kotlin/com/paypalserversdk/models/BillingPlan.kt)</code>

**OnError**: <code>[CreateBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/CreateBillingPlanError.kt)</code> holding <code>[CreateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/CreateBillingPlanError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[BillingPlan](src/main/kotlin/com/paypalserversdk/models/BillingPlan.kt), [CreateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/CreateBillingPlanError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>Subscription createSubscription(CreateSubscriptionOperationRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Creates a subscription.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    Subscription response = client.subscriptions().createSubscription(
            CreateSubscriptionOperationRequest.builder().build());
    // TODO: Handle 'response' of type Subscription
} catch (CreateSubscriptionException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Subscription, CreateSubscriptionError> result = client.subscriptions()
        .createSubscriptionAsResult(CreateSubscriptionOperationRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<Subscription>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreateSubscriptionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreateSubscriptionOperationRequest](src/main/kotlin/com/paypalserversdk/requests/CreateSubscriptionOperationRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[Subscription](src/main/kotlin/com/paypalserversdk/models/Subscription.kt)</code>

**OnError**: <code>[CreateSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/CreateSubscriptionError.kt)</code> holding <code>[CreateSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CreateSubscriptionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Subscription](src/main/kotlin/com/paypalserversdk/models/Subscription.kt), [CreateSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CreateSubscriptionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void deactivateBillingPlan(DeactivateBillingPlanRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Deactivates a plan, by ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.subscriptions().deactivateBillingPlan(
            DeactivateBillingPlanRequest.builder().id("some example string").build());
} catch (DeactivateBillingPlanException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, DeactivateBillingPlanError> result = client.subscriptions()
        .deactivateBillingPlanAsResult(DeactivateBillingPlanRequest.builder()
                .id("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<DeactivateBillingPlanError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[DeactivateBillingPlanRequest](src/main/kotlin/com/paypalserversdk/requests/DeactivateBillingPlanRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[DeactivateBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/DeactivateBillingPlanError.kt)</code> holding <code>[DeactivateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/DeactivateBillingPlanError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [DeactivateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/DeactivateBillingPlanError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>BillingPlan getBillingPlan(GetBillingPlanRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Shows details for a plan, by ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BillingPlan response = client.subscriptions().getBillingPlan(
            GetBillingPlanRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type BillingPlan
} catch (GetBillingPlanException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BillingPlan, GetBillingPlanError> result = client.subscriptions().getBillingPlanAsResult(
        GetBillingPlanRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BillingPlan>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetBillingPlanError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetBillingPlanRequest](src/main/kotlin/com/paypalserversdk/requests/GetBillingPlanRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BillingPlan](src/main/kotlin/com/paypalserversdk/models/BillingPlan.kt)</code>

**OnError**: <code>[GetBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/GetBillingPlanError.kt)</code> holding <code>[GetBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/GetBillingPlanError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[BillingPlan](src/main/kotlin/com/paypalserversdk/models/BillingPlan.kt), [GetBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/GetBillingPlanError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>Subscription getSubscription(GetSubscriptionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Shows details for a subscription, by ID.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    Subscription response = client.subscriptions().getSubscription(
            GetSubscriptionRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type Subscription
} catch (GetSubscriptionException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Subscription, GetSubscriptionError> result = client.subscriptions()
        .getSubscriptionAsResult(GetSubscriptionRequest.builder()
                .id("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<Subscription>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetSubscriptionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetSubscriptionRequest](src/main/kotlin/com/paypalserversdk/requests/GetSubscriptionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[Subscription](src/main/kotlin/com/paypalserversdk/models/Subscription.kt)</code>

**OnError**: <code>[GetSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/GetSubscriptionError.kt)</code> holding <code>[GetSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/GetSubscriptionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Subscription](src/main/kotlin/com/paypalserversdk/models/Subscription.kt), [GetSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/GetSubscriptionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PlanCollection listBillingPlans(ListBillingPlansRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Lists billing plans.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PlanCollection response = client.subscriptions().listBillingPlans(
            ListBillingPlansRequest.builder().build());
    // TODO: Handle 'response' of type PlanCollection
} catch (ListBillingPlansException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PlanCollection, ListBillingPlansError> result = client.subscriptions()
        .listBillingPlansAsResult(ListBillingPlansRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PlanCollection>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ListBillingPlansError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ListBillingPlansRequest](src/main/kotlin/com/paypalserversdk/requests/ListBillingPlansRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PlanCollection](src/main/kotlin/com/paypalserversdk/models/PlanCollection.kt)</code>

**OnError**: <code>[ListBillingPlansException](src/main/kotlin/com/paypalserversdk/errors/ListBillingPlansError.kt)</code> holding <code>[ListBillingPlansError](src/main/kotlin/com/paypalserversdk/errors/ListBillingPlansError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PlanCollection](src/main/kotlin/com/paypalserversdk/models/PlanCollection.kt), [ListBillingPlansError](src/main/kotlin/com/paypalserversdk/errors/ListBillingPlansError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>TransactionsList listSubscriptionTransactions(ListSubscriptionTransactionsRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Lists transactions for a subscription.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    TransactionsList response = client.subscriptions().listSubscriptionTransactions(
            ListSubscriptionTransactionsRequest.builder()
                    .id("some example string")
                    .startTime("some example string")
                    .endTime("some example string")
                    .build());
    // TODO: Handle 'response' of type TransactionsList
} catch (ListSubscriptionTransactionsException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<TransactionsList, ListSubscriptionTransactionsError> result = client.subscriptions()
        .listSubscriptionTransactionsAsResult(ListSubscriptionTransactionsRequest.builder()
                .id("some example string")
                .startTime("some example string")
                .endTime("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<TransactionsList>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ListSubscriptionTransactionsError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ListSubscriptionTransactionsRequest](src/main/kotlin/com/paypalserversdk/requests/ListSubscriptionTransactionsRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[TransactionsList](src/main/kotlin/com/paypalserversdk/models/TransactionsList.kt)</code>

**OnError**: <code>[ListSubscriptionTransactionsException](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionTransactionsError.kt)</code> holding <code>[ListSubscriptionTransactionsError](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionTransactionsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[TransactionsList](src/main/kotlin/com/paypalserversdk/models/TransactionsList.kt), [ListSubscriptionTransactionsError](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionTransactionsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SubscriptionCollection listSubscriptions(ListSubscriptionsRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

List all subscriptions for merchant account.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SubscriptionCollection response = client.subscriptions().listSubscriptions(
            ListSubscriptionsRequest.builder().build());
    // TODO: Handle 'response' of type SubscriptionCollection
} catch (ListSubscriptionsException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SubscriptionCollection, ListSubscriptionsError> result = client.subscriptions()
        .listSubscriptionsAsResult(ListSubscriptionsRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SubscriptionCollection>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ListSubscriptionsError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ListSubscriptionsRequest](src/main/kotlin/com/paypalserversdk/requests/ListSubscriptionsRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SubscriptionCollection](src/main/kotlin/com/paypalserversdk/models/SubscriptionCollection.kt)</code>

**OnError**: <code>[ListSubscriptionsException](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionsError.kt)</code> holding <code>[ListSubscriptionsError](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionsError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SubscriptionCollection](src/main/kotlin/com/paypalserversdk/models/SubscriptionCollection.kt), [ListSubscriptionsError](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionsError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void patchBillingPlan(PatchBillingPlanRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Updates a plan with the `CREATED` or `ACTIVE` status. For an `INACTIVE` plan, you can make only status updates. You can patch these attributes and objects: Attribute or object Operations description replace payment_preferences.auto_bill_outstanding replace taxes.percentage replace payment_preferences.payment_failure_threshold replace payment_preferences.setup_fee replace payment_preferences.setup_fee_failure_action replace name replace

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.subscriptions().patchBillingPlan(
            PatchBillingPlanRequest.builder().id("some example string").build());
} catch (PatchBillingPlanException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, PatchBillingPlanError> result = client.subscriptions().patchBillingPlanAsResult(
        PatchBillingPlanRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<PatchBillingPlanError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[PatchBillingPlanRequest](src/main/kotlin/com/paypalserversdk/requests/PatchBillingPlanRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[PatchBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/PatchBillingPlanError.kt)</code> holding <code>[PatchBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/PatchBillingPlanError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [PatchBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/PatchBillingPlanError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void patchSubscription(PatchSubscriptionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Updates a subscription which could be in ACTIVE or SUSPENDED status. You can override plan level default attributes by providing customised values for plan path in the patch request. You cannot update attributes that have already completed (Example - trial cycles can’t be updated if completed). Once overridden, changes to plan resource will not impact subscription. Any price update will not impact billing cycles within next 10 days (Applicable only for subscriptions funded by PayPal account). Following are the fields eligible for patch. Attribute or object Operations billing_info.outstanding_balance replace custom_id add,replace plan.billing_cycles[@sequence==n]. pricing_scheme.fixed_price add,replace plan.billing_cycles[@sequence==n]. pricing_scheme.tiers replace plan.billing_cycles[@sequence==n]. total_cycles replace plan.payment_preferences. auto_bill_outstanding replace plan.payment_preferences. payment_failure_threshold replace plan.taxes.inclusive add,replace plan.taxes.percentage add,replace shipping_amount add,replace start_time replace subscriber.shipping_address add,replace subscriber.payment_source (for subscriptions funded by card payments) replace

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.subscriptions().patchSubscription(
            PatchSubscriptionRequest.builder().id("some example string").build());
} catch (PatchSubscriptionException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, PatchSubscriptionError> result = client.subscriptions().patchSubscriptionAsResult(
        PatchSubscriptionRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<PatchSubscriptionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[PatchSubscriptionRequest](src/main/kotlin/com/paypalserversdk/requests/PatchSubscriptionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[PatchSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/PatchSubscriptionError.kt)</code> holding <code>[PatchSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/PatchSubscriptionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [PatchSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/PatchSubscriptionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>ModifySubscriptionResponse reviseSubscription(ReviseSubscriptionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Updates the quantity of the product or service in a subscription. You can also use this method to switch the plan and update the `shipping_amount`, `shipping_address` values for the subscription. This type of update requires the buyer's consent.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    ModifySubscriptionResponse response = client.subscriptions().reviseSubscription(
            ReviseSubscriptionRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type ModifySubscriptionResponse
} catch (ReviseSubscriptionException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ModifySubscriptionResponse, ReviseSubscriptionError> result = client.subscriptions()
        .reviseSubscriptionAsResult(ReviseSubscriptionRequest.builder()
                .id("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<ModifySubscriptionResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ReviseSubscriptionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ReviseSubscriptionRequest](src/main/kotlin/com/paypalserversdk/requests/ReviseSubscriptionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[ModifySubscriptionResponse](src/main/kotlin/com/paypalserversdk/models/ModifySubscriptionResponse.kt)</code>

**OnError**: <code>[ReviseSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/ReviseSubscriptionError.kt)</code> holding <code>[ReviseSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/ReviseSubscriptionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[ModifySubscriptionResponse](src/main/kotlin/com/paypalserversdk/models/ModifySubscriptionResponse.kt), [ReviseSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/ReviseSubscriptionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void suspendSubscription(SuspendSubscriptionRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Suspends the subscription.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.subscriptions().suspendSubscription(
            SuspendSubscriptionRequest.builder().id("some example string").build());
} catch (SuspendSubscriptionException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, SuspendSubscriptionError> result = client.subscriptions()
        .suspendSubscriptionAsResult(SuspendSubscriptionRequest.builder()
                .id("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<SuspendSubscriptionError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SuspendSubscriptionRequest](src/main/kotlin/com/paypalserversdk/requests/SuspendSubscriptionRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[SuspendSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/SuspendSubscriptionError.kt)</code> holding <code>[SuspendSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/SuspendSubscriptionError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [SuspendSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/SuspendSubscriptionError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void updateBillingPlanPricingSchemes(UpdateBillingPlanPricingSchemesRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Updates pricing for a plan. For example, you can update a regular billing cycle from $5 per month to $7 per month.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.subscriptions().updateBillingPlanPricingSchemes(
            UpdateBillingPlanPricingSchemesRequest.builder().id("some example string").build());
} catch (UpdateBillingPlanPricingSchemesException e) {
    e.getError().subscriptionError().ifPresent(error -> {
        // TODO: Handle 'error' of type SubscriptionError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, UpdateBillingPlanPricingSchemesError> result = client.subscriptions()
        .updateBillingPlanPricingSchemesAsResult(UpdateBillingPlanPricingSchemesRequest.builder()
                .id("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<UpdateBillingPlanPricingSchemesError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[UpdateBillingPlanPricingSchemesRequest](src/main/kotlin/com/paypalserversdk/requests/UpdateBillingPlanPricingSchemesRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[UpdateBillingPlanPricingSchemesException](src/main/kotlin/com/paypalserversdk/errors/UpdateBillingPlanPricingSchemesError.kt)</code> holding <code>[UpdateBillingPlanPricingSchemesError](src/main/kotlin/com/paypalserversdk/errors/UpdateBillingPlanPricingSchemesError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [UpdateBillingPlanPricingSchemesError](src/main/kotlin/com/paypalserversdk/errors/UpdateBillingPlanPricingSchemesError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## TransactionSearch

> Source: [TransactionSearch](src/main/kotlin/com/paypalserversdk/api/TransactionSearch.kt)

<details>
<summary><code>BalancesResponse searchBalances(SearchBalancesRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

List all balances. Specify date time to list balances for that time that appear in the response. Notes: It takes a maximum of three hours for balances to appear in the list balances call. This call lists balances upto the previous three years.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    BalancesResponse response = client.transactionSearch().searchBalances(
            SearchBalancesRequest.builder().build());
    // TODO: Handle 'response' of type BalancesResponse
} catch (SearchBalancesException e) {
    e.getError().defaultError().ifPresent(error -> {
        // TODO: Handle 'error' of type DefaultError
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BalancesResponse, SearchBalancesError> result = client.transactionSearch()
        .searchBalancesAsResult(SearchBalancesRequest.builder().build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<BalancesResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<SearchBalancesError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchBalancesRequest](src/main/kotlin/com/paypalserversdk/requests/SearchBalancesRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[BalancesResponse](src/main/kotlin/com/paypalserversdk/models/BalancesResponse.kt)</code>

**OnError**: <code>[SearchBalancesException](src/main/kotlin/com/paypalserversdk/errors/SearchBalancesError.kt)</code> holding <code>[SearchBalancesError](src/main/kotlin/com/paypalserversdk/errors/SearchBalancesError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[BalancesResponse](src/main/kotlin/com/paypalserversdk/models/BalancesResponse.kt), [SearchBalancesError](src/main/kotlin/com/paypalserversdk/errors/SearchBalancesError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SearchResponse searchTransactions(SearchTransactionsRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Lists transactions. Specify one or more query parameters to filter the transaction that appear in the response. Notes: If you specify one or more optional query parameters, the ending_balance response field is empty. It takes a maximum of three hours for executed transactions to appear in the list transactions call. This call lists transaction for the previous three years.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SearchResponse response = client.transactionSearch().searchTransactions(
            SearchTransactionsRequest.builder()
                    .startDate("some example string")
                    .endDate("some example string")
                    .build());
    // TODO: Handle 'response' of type SearchResponse
} catch (RawErrorException e) {
    RawError error = e.getError();
    // TODO: Handle 'error' of type RawError
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SearchResponse, RawError> result = client.transactionSearch().searchTransactionsAsResult(
        SearchTransactionsRequest.builder()
                .startDate("some example string")
                .endDate("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SearchResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<RawError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[SearchTransactionsRequest](src/main/kotlin/com/paypalserversdk/requests/SearchTransactionsRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SearchResponse](src/main/kotlin/com/paypalserversdk/models/SearchResponse.kt)</code>

**OnError**: <code>[RawErrorException](src/main/kotlin/com/paypalserversdk/core/exceptions/RawErrorException.kt)</code> holding <code>[RawError](src/main/kotlin/com/paypalserversdk/core/errorresponse/RawError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SearchResponse](src/main/kotlin/com/paypalserversdk/models/SearchResponse.kt), [RawError](src/main/kotlin/com/paypalserversdk/core/errorresponse/RawError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## Vault

> Source: [Vault](src/main/kotlin/com/paypalserversdk/api/Vault.kt)

<details>
<summary><code>PaymentTokenResponse createPaymentToken(CreatePaymentTokenRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Creates a Payment Token from the given payment source and adds it to the Vault of the associated customer.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PaymentTokenResponse response = client.vault().createPaymentToken(
            CreatePaymentTokenRequest.builder()
                    .body(PaymentTokenRequest.builder()
                            .paymentSource(PaymentTokenRequestPaymentSource.builder().build())
                            .build())
                    .build());
    // TODO: Handle 'response' of type PaymentTokenResponse
} catch (CreatePaymentTokenException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentTokenResponse, CreatePaymentTokenError> result = client.vault()
        .createPaymentTokenAsResult(CreatePaymentTokenRequest.builder()
                .body(PaymentTokenRequest.builder()
                        .paymentSource(PaymentTokenRequestPaymentSource.builder().build())
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PaymentTokenResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreatePaymentTokenError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreatePaymentTokenRequest](src/main/kotlin/com/paypalserversdk/requests/CreatePaymentTokenRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PaymentTokenResponse](src/main/kotlin/com/paypalserversdk/models/PaymentTokenResponse.kt)</code>

**OnError**: <code>[CreatePaymentTokenException](src/main/kotlin/com/paypalserversdk/errors/CreatePaymentTokenError.kt)</code> holding <code>[CreatePaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/CreatePaymentTokenError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentTokenResponse](src/main/kotlin/com/paypalserversdk/models/PaymentTokenResponse.kt), [CreatePaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/CreatePaymentTokenError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SetupTokenResponse createSetupToken(CreateSetupTokenRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Creates a Setup Token from the given payment source and adds it to the Vault of the associated customer.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SetupTokenResponse response = client.vault().createSetupToken(
            CreateSetupTokenRequest.builder()
                    .body(SetupTokenRequest.builder()
                            .paymentSource(SetupTokenRequestPaymentSource.builder().build())
                            .build())
                    .build());
    // TODO: Handle 'response' of type SetupTokenResponse
} catch (CreateSetupTokenException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SetupTokenResponse, CreateSetupTokenError> result = client.vault()
        .createSetupTokenAsResult(CreateSetupTokenRequest.builder()
                .body(SetupTokenRequest.builder()
                        .paymentSource(SetupTokenRequestPaymentSource.builder().build())
                        .build())
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SetupTokenResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<CreateSetupTokenError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[CreateSetupTokenRequest](src/main/kotlin/com/paypalserversdk/requests/CreateSetupTokenRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SetupTokenResponse](src/main/kotlin/com/paypalserversdk/models/SetupTokenResponse.kt)</code>

**OnError**: <code>[CreateSetupTokenException](src/main/kotlin/com/paypalserversdk/errors/CreateSetupTokenError.kt)</code> holding <code>[CreateSetupTokenError](src/main/kotlin/com/paypalserversdk/errors/CreateSetupTokenError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SetupTokenResponse](src/main/kotlin/com/paypalserversdk/models/SetupTokenResponse.kt), [CreateSetupTokenError](src/main/kotlin/com/paypalserversdk/errors/CreateSetupTokenError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>void deletePaymentToken(DeletePaymentTokenRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Delete the payment token associated with the payment token id.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    client.vault().deletePaymentToken(
            DeletePaymentTokenRequest.builder().id("some example string").build());
} catch (DeletePaymentTokenException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, DeletePaymentTokenError> result = client.vault().deletePaymentTokenAsResult(
        DeletePaymentTokenRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle the success; the response has no content
} else {
    // TODO: Handle 'result.getError()' of type Optional<DeletePaymentTokenError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[DeletePaymentTokenRequest](src/main/kotlin/com/paypalserversdk/requests/DeletePaymentTokenRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: No content

**OnError**: <code>[DeletePaymentTokenException](src/main/kotlin/com/paypalserversdk/errors/DeletePaymentTokenError.kt)</code> holding <code>[DeletePaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/DeletePaymentTokenError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [DeletePaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/DeletePaymentTokenError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>PaymentTokenResponse getPaymentToken(GetPaymentTokenRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns a readable representation of vaulted payment source associated with the payment token id.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    PaymentTokenResponse response = client.vault().getPaymentToken(
            GetPaymentTokenRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type PaymentTokenResponse
} catch (GetPaymentTokenException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentTokenResponse, GetPaymentTokenError> result = client.vault()
        .getPaymentTokenAsResult(GetPaymentTokenRequest.builder()
                .id("some example string")
                .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<PaymentTokenResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetPaymentTokenError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetPaymentTokenRequest](src/main/kotlin/com/paypalserversdk/requests/GetPaymentTokenRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[PaymentTokenResponse](src/main/kotlin/com/paypalserversdk/models/PaymentTokenResponse.kt)</code>

**OnError**: <code>[GetPaymentTokenException](src/main/kotlin/com/paypalserversdk/errors/GetPaymentTokenError.kt)</code> holding <code>[GetPaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/GetPaymentTokenError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentTokenResponse](src/main/kotlin/com/paypalserversdk/models/PaymentTokenResponse.kt), [GetPaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/GetPaymentTokenError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>SetupTokenResponse getSetupToken(GetSetupTokenRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns a readable representation of temporarily vaulted payment source associated with the setup token id.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    SetupTokenResponse response = client.vault().getSetupToken(
            GetSetupTokenRequest.builder().id("some example string").build());
    // TODO: Handle 'response' of type SetupTokenResponse
} catch (GetSetupTokenException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SetupTokenResponse, GetSetupTokenError> result = client.vault().getSetupTokenAsResult(
        GetSetupTokenRequest.builder().id("some example string").build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<SetupTokenResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<GetSetupTokenError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[GetSetupTokenRequest](src/main/kotlin/com/paypalserversdk/requests/GetSetupTokenRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[SetupTokenResponse](src/main/kotlin/com/paypalserversdk/models/SetupTokenResponse.kt)</code>

**OnError**: <code>[GetSetupTokenException](src/main/kotlin/com/paypalserversdk/errors/GetSetupTokenError.kt)</code> holding <code>[GetSetupTokenError](src/main/kotlin/com/paypalserversdk/errors/GetSetupTokenError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SetupTokenResponse](src/main/kotlin/com/paypalserversdk/models/SetupTokenResponse.kt), [GetSetupTokenError](src/main/kotlin/com/paypalserversdk/errors/GetSetupTokenError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CustomerVaultPaymentTokensResponse listCustomerPaymentTokens(ListCustomerPaymentTokensRequest request)</code></summary>

<dl>
<dd>

### Description

<dl>
<dd>

Returns all payment tokens for a customer.

</dd>
</dl>

### Usage

<dl>
<dd>

```java
try {
    CustomerVaultPaymentTokensResponse response = client.vault().listCustomerPaymentTokens(
            ListCustomerPaymentTokensRequest.builder().customerId("some example string").build());
    // TODO: Handle 'response' of type CustomerVaultPaymentTokensResponse
} catch (ListCustomerPaymentTokensException e) {
    e.getError().error().ifPresent(error -> {
        // TODO: Handle 'error' of type Error
    });
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CustomerVaultPaymentTokensResponse, ListCustomerPaymentTokensError> result =
        client.vault().listCustomerPaymentTokensAsResult(
                ListCustomerPaymentTokensRequest.builder()
                        .customerId("some example string")
                        .build());
if (result.isSuccess()) {
    // TODO: Handle 'result.getResponse()' of type Optional<CustomerVaultPaymentTokensResponse>
} else {
    // TODO: Handle 'result.getError()' of type Optional<ListCustomerPaymentTokensError>
}
```

</dd>
</dl>

### Request

<dl>
<dd>

<code>[ListCustomerPaymentTokensRequest](src/main/kotlin/com/paypalserversdk/requests/ListCustomerPaymentTokensRequest.kt)</code>

</dd>
</dl>

### Response

<dl>
<dd>

**OnSuccess**: <code>[CustomerVaultPaymentTokensResponse](src/main/kotlin/com/paypalserversdk/models/CustomerVaultPaymentTokensResponse.kt)</code>

**OnError**: <code>[ListCustomerPaymentTokensException](src/main/kotlin/com/paypalserversdk/errors/ListCustomerPaymentTokensError.kt)</code> holding <code>[ListCustomerPaymentTokensError](src/main/kotlin/com/paypalserversdk/errors/ListCustomerPaymentTokensError.kt)</code>

**As ApiResult**: <code>[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[CustomerVaultPaymentTokensResponse](src/main/kotlin/com/paypalserversdk/models/CustomerVaultPaymentTokensResponse.kt), [ListCustomerPaymentTokensError](src/main/kotlin/com/paypalserversdk/errors/ListCustomerPaymentTokensError.kt)&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

