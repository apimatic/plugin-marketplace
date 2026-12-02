# Async Reference

Every operation of `PayPalServerSdkAsyncClient`, the asynchronous client that `client.async()` returns, is listed below in two forms. Both return a `CompletableFuture` and send the request without blocking the calling thread. The method named after the operation completes with the response, and exceptionally on an error status. Its `…AsResult` sibling completes with `ApiResult<T, E>` instead, holding the status code, the headers and either the response or the error, and never completes exceptionally for an error status. The samples wait with `join()`, which throws `CompletionException` when the call failed; its cause is the exception the synchronous client throws for the same failure: the operation's own exception when the spec declares an error type for it, `RawErrorException` when it declares none, and otherwise `SdkConnectionException`, `SdkTimeoutException`, `ResponseDeserializationException` or `AuthException`. The synchronous client is covered in [api-reference.md](api-reference.md).

> Source: [PayPalServerSdkAsyncClient](src/main/kotlin/com/paypalserversdk/PayPalServerSdkAsyncClient.kt)

## AsyncOrders

> Source: [AsyncOrders](src/main/kotlin/com/paypalserversdk/api/async/AsyncOrders.kt)

<details>
<summary><code>CompletableFuture&lt;OrderAuthorizeResponse&gt; authorizeOrder(AuthorizeOrderRequest request)</code></summary>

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
    OrderAuthorizeResponse response = client.async()
            .orders()
            .authorizeOrder(AuthorizeOrderRequest.builder().id("some example string").build())
            .join();
    // TODO: Handle 'response' of type OrderAuthorizeResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof AuthorizeOrderException) {
        AuthorizeOrderException cause = (AuthorizeOrderException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<OrderAuthorizeResponse, AuthorizeOrderError> result = client.async()
        .orders()
        .authorizeOrderAsResult(AuthorizeOrderRequest.builder().id("some example string").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[AuthorizeOrderException](src/main/kotlin/com/paypalserversdk/errors/AuthorizeOrderError.kt)</code> holding <code>[AuthorizeOrderError](src/main/kotlin/com/paypalserversdk/errors/AuthorizeOrderError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[OrderAuthorizeResponse](src/main/kotlin/com/paypalserversdk/models/OrderAuthorizeResponse.kt), [AuthorizeOrderError](src/main/kotlin/com/paypalserversdk/errors/AuthorizeOrderError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Order&gt; captureOrder(CaptureOrderRequest request)</code></summary>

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
    Order response = client.async()
            .orders()
            .captureOrder(CaptureOrderRequest.builder().id("some example string").build())
            .join();
    // TODO: Handle 'response' of type Order
} catch (CompletionException e) {
    if (e.getCause() instanceof CaptureOrderException) {
        CaptureOrderException cause = (CaptureOrderException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, CaptureOrderError> result = client.async()
        .orders()
        .captureOrderAsResult(CaptureOrderRequest.builder().id("some example string").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CaptureOrderException](src/main/kotlin/com/paypalserversdk/errors/CaptureOrderError.kt)</code> holding <code>[CaptureOrderError](src/main/kotlin/com/paypalserversdk/errors/CaptureOrderError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [CaptureOrderError](src/main/kotlin/com/paypalserversdk/errors/CaptureOrderError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Order&gt; confirmOrder(ConfirmOrderOperationRequest request)</code></summary>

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
    Order response = client.async()
            .orders()
            .confirmOrder(ConfirmOrderOperationRequest.builder().id("some example string").build())
            .join();
    // TODO: Handle 'response' of type Order
} catch (CompletionException e) {
    if (e.getCause() instanceof ConfirmOrderException) {
        ConfirmOrderException cause = (ConfirmOrderException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, ConfirmOrderError> result = client.async()
        .orders()
        .confirmOrderAsResult(ConfirmOrderOperationRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ConfirmOrderException](src/main/kotlin/com/paypalserversdk/errors/ConfirmOrderError.kt)</code> holding <code>[ConfirmOrderError](src/main/kotlin/com/paypalserversdk/errors/ConfirmOrderError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [ConfirmOrderError](src/main/kotlin/com/paypalserversdk/errors/ConfirmOrderError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Order&gt; createOrder(CreateOrderRequest request)</code></summary>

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
    Order response = client.async()
            .orders()
            .createOrder(CreateOrderRequest.builder()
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
                    .build())
            .join();
    // TODO: Handle 'response' of type Order
} catch (CompletionException e) {
    if (e.getCause() instanceof CreateOrderException) {
        CreateOrderException cause = (CreateOrderException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, CreateOrderError> result = client.async()
        .orders()
        .createOrderAsResult(CreateOrderRequest.builder()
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
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreateOrderException](src/main/kotlin/com/paypalserversdk/errors/CreateOrderError.kt)</code> holding <code>[CreateOrderError](src/main/kotlin/com/paypalserversdk/errors/CreateOrderError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [CreateOrderError](src/main/kotlin/com/paypalserversdk/errors/CreateOrderError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Order&gt; createOrderTracking(CreateOrderTrackingRequest request)</code></summary>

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
    Order response = client.async()
            .orders()
            .createOrderTracking(CreateOrderTrackingRequest.builder()
                    .id("some example string")
                    .body(OrderTrackerRequest.builder().captureId("some example string").build())
                    .build())
            .join();
    // TODO: Handle 'response' of type Order
} catch (CompletionException e) {
    if (e.getCause() instanceof CreateOrderTrackingException) {
        CreateOrderTrackingException cause = (CreateOrderTrackingException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, CreateOrderTrackingError> result = client.async()
        .orders()
        .createOrderTrackingAsResult(CreateOrderTrackingRequest.builder()
                .id("some example string")
                .body(OrderTrackerRequest.builder().captureId("some example string").build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreateOrderTrackingException](src/main/kotlin/com/paypalserversdk/errors/CreateOrderTrackingError.kt)</code> holding <code>[CreateOrderTrackingError](src/main/kotlin/com/paypalserversdk/errors/CreateOrderTrackingError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [CreateOrderTrackingError](src/main/kotlin/com/paypalserversdk/errors/CreateOrderTrackingError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Order&gt; getOrder(GetOrderRequest request)</code></summary>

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
    Order response = client.async()
            .orders()
            .getOrder(GetOrderRequest.builder().id("some example string").build())
            .join();
    // TODO: Handle 'response' of type Order
} catch (CompletionException e) {
    if (e.getCause() instanceof GetOrderException) {
        GetOrderException cause = (GetOrderException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Order, GetOrderError> result = client.async()
        .orders()
        .getOrderAsResult(GetOrderRequest.builder().id("some example string").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetOrderException](src/main/kotlin/com/paypalserversdk/errors/GetOrderError.kt)</code> holding <code>[GetOrderError](src/main/kotlin/com/paypalserversdk/errors/GetOrderError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Order](src/main/kotlin/com/paypalserversdk/models/Order.kt), [GetOrderError](src/main/kotlin/com/paypalserversdk/errors/GetOrderError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; patchOrder(PatchOrderRequest request)</code></summary>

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
    client.async()
            .orders()
            .patchOrder(PatchOrderRequest.builder().id("some example string").build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof PatchOrderException) {
        PatchOrderException cause = (PatchOrderException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, PatchOrderError> result = client.async()
        .orders()
        .patchOrderAsResult(PatchOrderRequest.builder().id("some example string").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[PatchOrderException](src/main/kotlin/com/paypalserversdk/errors/PatchOrderError.kt)</code> holding <code>[PatchOrderError](src/main/kotlin/com/paypalserversdk/errors/PatchOrderError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [PatchOrderError](src/main/kotlin/com/paypalserversdk/errors/PatchOrderError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; updateOrderTracking(UpdateOrderTrackingRequest request)</code></summary>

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
    client.async()
            .orders()
            .updateOrderTracking(UpdateOrderTrackingRequest.builder()
                    .id("some example string")
                    .trackerId("some example string")
                    .build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof UpdateOrderTrackingException) {
        UpdateOrderTrackingException cause = (UpdateOrderTrackingException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, UpdateOrderTrackingError> result = client.async()
        .orders()
        .updateOrderTrackingAsResult(UpdateOrderTrackingRequest.builder()
                .id("some example string")
                .trackerId("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[UpdateOrderTrackingException](src/main/kotlin/com/paypalserversdk/errors/UpdateOrderTrackingError.kt)</code> holding <code>[UpdateOrderTrackingError](src/main/kotlin/com/paypalserversdk/errors/UpdateOrderTrackingError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [UpdateOrderTrackingError](src/main/kotlin/com/paypalserversdk/errors/UpdateOrderTrackingError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncPayments

> Source: [AsyncPayments](src/main/kotlin/com/paypalserversdk/api/async/AsyncPayments.kt)

<details>
<summary><code>CompletableFuture&lt;CapturedPayment&gt; captureAuthorizedPayment(CaptureAuthorizedPaymentRequest request)</code></summary>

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
    CapturedPayment response = client.async()
            .payments()
            .captureAuthorizedPayment(CaptureAuthorizedPaymentRequest.builder()
                    .authorizationId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type CapturedPayment
} catch (CompletionException e) {
    if (e.getCause() instanceof CaptureAuthorizedPaymentException) {
        CaptureAuthorizedPaymentException cause = (CaptureAuthorizedPaymentException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CapturedPayment, CaptureAuthorizedPaymentError> result = client.async()
        .payments()
        .captureAuthorizedPaymentAsResult(CaptureAuthorizedPaymentRequest.builder()
                .authorizationId("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CaptureAuthorizedPaymentException](src/main/kotlin/com/paypalserversdk/errors/CaptureAuthorizedPaymentError.kt)</code> holding <code>[CaptureAuthorizedPaymentError](src/main/kotlin/com/paypalserversdk/errors/CaptureAuthorizedPaymentError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[CapturedPayment](src/main/kotlin/com/paypalserversdk/models/CapturedPayment.kt), [CaptureAuthorizedPaymentError](src/main/kotlin/com/paypalserversdk/errors/CaptureAuthorizedPaymentError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PaymentAuthorization&gt; getAuthorizedPayment(GetAuthorizedPaymentRequest request)</code></summary>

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
    PaymentAuthorization response = client.async()
            .payments()
            .getAuthorizedPayment(GetAuthorizedPaymentRequest.builder()
                    .authorizationId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type PaymentAuthorization
} catch (CompletionException e) {
    if (e.getCause() instanceof GetAuthorizedPaymentException) {
        GetAuthorizedPaymentException cause = (GetAuthorizedPaymentException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentAuthorization, GetAuthorizedPaymentError> result = client.async()
        .payments()
        .getAuthorizedPaymentAsResult(GetAuthorizedPaymentRequest.builder()
                .authorizationId("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetAuthorizedPaymentException](src/main/kotlin/com/paypalserversdk/errors/GetAuthorizedPaymentError.kt)</code> holding <code>[GetAuthorizedPaymentError](src/main/kotlin/com/paypalserversdk/errors/GetAuthorizedPaymentError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentAuthorization](src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt), [GetAuthorizedPaymentError](src/main/kotlin/com/paypalserversdk/errors/GetAuthorizedPaymentError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CapturedPayment&gt; getCapturedPayment(GetCapturedPaymentRequest request)</code></summary>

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
    CapturedPayment response = client.async()
            .payments()
            .getCapturedPayment(GetCapturedPaymentRequest.builder()
                    .captureId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type CapturedPayment
} catch (CompletionException e) {
    if (e.getCause() instanceof GetCapturedPaymentException) {
        GetCapturedPaymentException cause = (GetCapturedPaymentException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CapturedPayment, GetCapturedPaymentError> result = client.async()
        .payments()
        .getCapturedPaymentAsResult(GetCapturedPaymentRequest.builder()
                .captureId("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetCapturedPaymentException](src/main/kotlin/com/paypalserversdk/errors/GetCapturedPaymentError.kt)</code> holding <code>[GetCapturedPaymentError](src/main/kotlin/com/paypalserversdk/errors/GetCapturedPaymentError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[CapturedPayment](src/main/kotlin/com/paypalserversdk/models/CapturedPayment.kt), [GetCapturedPaymentError](src/main/kotlin/com/paypalserversdk/errors/GetCapturedPaymentError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Refund&gt; getRefund(GetRefundRequest request)</code></summary>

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
    Refund response = client.async()
            .payments()
            .getRefund(GetRefundRequest.builder().refundId("some example string").build())
            .join();
    // TODO: Handle 'response' of type Refund
} catch (CompletionException e) {
    if (e.getCause() instanceof GetRefundException) {
        GetRefundException cause = (GetRefundException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Refund, GetRefundError> result = client.async()
        .payments()
        .getRefundAsResult(GetRefundRequest.builder().refundId("some example string").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetRefundException](src/main/kotlin/com/paypalserversdk/errors/GetRefundError.kt)</code> holding <code>[GetRefundError](src/main/kotlin/com/paypalserversdk/errors/GetRefundError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Refund](src/main/kotlin/com/paypalserversdk/models/Refund.kt), [GetRefundError](src/main/kotlin/com/paypalserversdk/errors/GetRefundError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PaymentAuthorization&gt; reauthorizePayment(ReauthorizePaymentRequest request)</code></summary>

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
    PaymentAuthorization response = client.async()
            .payments()
            .reauthorizePayment(ReauthorizePaymentRequest.builder()
                    .authorizationId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type PaymentAuthorization
} catch (CompletionException e) {
    if (e.getCause() instanceof ReauthorizePaymentException) {
        ReauthorizePaymentException cause = (ReauthorizePaymentException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentAuthorization, ReauthorizePaymentError> result = client.async()
        .payments()
        .reauthorizePaymentAsResult(ReauthorizePaymentRequest.builder()
                .authorizationId("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ReauthorizePaymentException](src/main/kotlin/com/paypalserversdk/errors/ReauthorizePaymentError.kt)</code> holding <code>[ReauthorizePaymentError](src/main/kotlin/com/paypalserversdk/errors/ReauthorizePaymentError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentAuthorization](src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt), [ReauthorizePaymentError](src/main/kotlin/com/paypalserversdk/errors/ReauthorizePaymentError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Refund&gt; refundCapturedPayment(RefundCapturedPaymentRequest request)</code></summary>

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
    Refund response = client.async()
            .payments()
            .refundCapturedPayment(RefundCapturedPaymentRequest.builder()
                    .captureId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type Refund
} catch (CompletionException e) {
    if (e.getCause() instanceof RefundCapturedPaymentException) {
        RefundCapturedPaymentException cause = (RefundCapturedPaymentException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Refund, RefundCapturedPaymentError> result = client.async()
        .payments()
        .refundCapturedPaymentAsResult(RefundCapturedPaymentRequest.builder()
                .captureId("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[RefundCapturedPaymentException](src/main/kotlin/com/paypalserversdk/errors/RefundCapturedPaymentError.kt)</code> holding <code>[RefundCapturedPaymentError](src/main/kotlin/com/paypalserversdk/errors/RefundCapturedPaymentError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Refund](src/main/kotlin/com/paypalserversdk/models/Refund.kt), [RefundCapturedPaymentError](src/main/kotlin/com/paypalserversdk/errors/RefundCapturedPaymentError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PaymentAuthorization&gt; voidPayment(VoidPaymentRequest request)</code></summary>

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
    PaymentAuthorization response = client.async()
            .payments()
            .voidPayment(VoidPaymentRequest.builder()
                    .authorizationId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type PaymentAuthorization
} catch (CompletionException e) {
    if (e.getCause() instanceof VoidPaymentException) {
        VoidPaymentException cause = (VoidPaymentException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentAuthorization, VoidPaymentError> result = client.async()
        .payments()
        .voidPaymentAsResult(VoidPaymentRequest.builder()
                .authorizationId("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[VoidPaymentException](src/main/kotlin/com/paypalserversdk/errors/VoidPaymentError.kt)</code> holding <code>[VoidPaymentError](src/main/kotlin/com/paypalserversdk/errors/VoidPaymentError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentAuthorization](src/main/kotlin/com/paypalserversdk/models/PaymentAuthorization.kt), [VoidPaymentError](src/main/kotlin/com/paypalserversdk/errors/VoidPaymentError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncSubscriptions

> Source: [AsyncSubscriptions](src/main/kotlin/com/paypalserversdk/api/async/AsyncSubscriptions.kt)

<details>
<summary><code>CompletableFuture&lt;Void&gt; activateBillingPlan(ActivateBillingPlanRequest request)</code></summary>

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
    client.async()
            .subscriptions()
            .activateBillingPlan(ActivateBillingPlanRequest.builder()
                    .id("some example string")
                    .build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof ActivateBillingPlanException) {
        ActivateBillingPlanException cause = (ActivateBillingPlanException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, ActivateBillingPlanError> result = client.async()
        .subscriptions()
        .activateBillingPlanAsResult(ActivateBillingPlanRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ActivateBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/ActivateBillingPlanError.kt)</code> holding <code>[ActivateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/ActivateBillingPlanError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [ActivateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/ActivateBillingPlanError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; activateSubscription(ActivateSubscriptionOperationRequest request)</code></summary>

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
    client.async()
            .subscriptions()
            .activateSubscription(ActivateSubscriptionOperationRequest.builder()
                    .id("some example string")
                    .build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof ActivateSubscriptionException) {
        ActivateSubscriptionException cause = (ActivateSubscriptionException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, ActivateSubscriptionError> result = client.async()
        .subscriptions()
        .activateSubscriptionAsResult(ActivateSubscriptionOperationRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ActivateSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/ActivateSubscriptionError.kt)</code> holding <code>[ActivateSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/ActivateSubscriptionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [ActivateSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/ActivateSubscriptionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; cancelSubscription(CancelSubscriptionOperationRequest request)</code></summary>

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
    client.async()
            .subscriptions()
            .cancelSubscription(CancelSubscriptionOperationRequest.builder()
                    .id("some example string")
                    .build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof CancelSubscriptionException) {
        CancelSubscriptionException cause = (CancelSubscriptionException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, CancelSubscriptionError> result = client.async()
        .subscriptions()
        .cancelSubscriptionAsResult(CancelSubscriptionOperationRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CancelSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/CancelSubscriptionError.kt)</code> holding <code>[CancelSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CancelSubscriptionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [CancelSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CancelSubscriptionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SubscriptionTransactionDetails&gt; captureSubscription(CaptureSubscriptionOperationRequest request)</code></summary>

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
    SubscriptionTransactionDetails response = client.async()
            .subscriptions()
            .captureSubscription(CaptureSubscriptionOperationRequest.builder()
                    .id("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type SubscriptionTransactionDetails
} catch (CompletionException e) {
    if (e.getCause() instanceof CaptureSubscriptionException) {
        CaptureSubscriptionException cause = (CaptureSubscriptionException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SubscriptionTransactionDetails, CaptureSubscriptionError> result = client.async()
        .subscriptions()
        .captureSubscriptionAsResult(CaptureSubscriptionOperationRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CaptureSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/CaptureSubscriptionError.kt)</code> holding <code>[CaptureSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CaptureSubscriptionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SubscriptionTransactionDetails](src/main/kotlin/com/paypalserversdk/models/SubscriptionTransactionDetails.kt), [CaptureSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CaptureSubscriptionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BillingPlan&gt; createBillingPlan(CreateBillingPlanRequest request)</code></summary>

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
    BillingPlan response = client.async()
            .subscriptions()
            .createBillingPlan(CreateBillingPlanRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type BillingPlan
} catch (CompletionException e) {
    if (e.getCause() instanceof CreateBillingPlanException) {
        CreateBillingPlanException cause = (CreateBillingPlanException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BillingPlan, CreateBillingPlanError> result = client.async()
        .subscriptions()
        .createBillingPlanAsResult(CreateBillingPlanRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreateBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/CreateBillingPlanError.kt)</code> holding <code>[CreateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/CreateBillingPlanError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[BillingPlan](src/main/kotlin/com/paypalserversdk/models/BillingPlan.kt), [CreateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/CreateBillingPlanError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Subscription&gt; createSubscription(CreateSubscriptionOperationRequest request)</code></summary>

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
    Subscription response = client.async()
            .subscriptions()
            .createSubscription(CreateSubscriptionOperationRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type Subscription
} catch (CompletionException e) {
    if (e.getCause() instanceof CreateSubscriptionException) {
        CreateSubscriptionException cause = (CreateSubscriptionException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Subscription, CreateSubscriptionError> result = client.async()
        .subscriptions()
        .createSubscriptionAsResult(CreateSubscriptionOperationRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreateSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/CreateSubscriptionError.kt)</code> holding <code>[CreateSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CreateSubscriptionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Subscription](src/main/kotlin/com/paypalserversdk/models/Subscription.kt), [CreateSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/CreateSubscriptionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; deactivateBillingPlan(DeactivateBillingPlanRequest request)</code></summary>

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
    client.async()
            .subscriptions()
            .deactivateBillingPlan(DeactivateBillingPlanRequest.builder()
                    .id("some example string")
                    .build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof DeactivateBillingPlanException) {
        DeactivateBillingPlanException cause = (DeactivateBillingPlanException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, DeactivateBillingPlanError> result = client.async()
        .subscriptions()
        .deactivateBillingPlanAsResult(DeactivateBillingPlanRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[DeactivateBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/DeactivateBillingPlanError.kt)</code> holding <code>[DeactivateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/DeactivateBillingPlanError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [DeactivateBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/DeactivateBillingPlanError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;BillingPlan&gt; getBillingPlan(GetBillingPlanRequest request)</code></summary>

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
    BillingPlan response = client.async()
            .subscriptions()
            .getBillingPlan(GetBillingPlanRequest.builder().id("some example string").build())
            .join();
    // TODO: Handle 'response' of type BillingPlan
} catch (CompletionException e) {
    if (e.getCause() instanceof GetBillingPlanException) {
        GetBillingPlanException cause = (GetBillingPlanException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BillingPlan, GetBillingPlanError> result = client.async()
        .subscriptions()
        .getBillingPlanAsResult(GetBillingPlanRequest.builder().id("some example string").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/GetBillingPlanError.kt)</code> holding <code>[GetBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/GetBillingPlanError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[BillingPlan](src/main/kotlin/com/paypalserversdk/models/BillingPlan.kt), [GetBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/GetBillingPlanError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Subscription&gt; getSubscription(GetSubscriptionRequest request)</code></summary>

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
    Subscription response = client.async()
            .subscriptions()
            .getSubscription(GetSubscriptionRequest.builder().id("some example string").build())
            .join();
    // TODO: Handle 'response' of type Subscription
} catch (CompletionException e) {
    if (e.getCause() instanceof GetSubscriptionException) {
        GetSubscriptionException cause = (GetSubscriptionException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Subscription, GetSubscriptionError> result = client.async()
        .subscriptions()
        .getSubscriptionAsResult(GetSubscriptionRequest.builder().id("some example string").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/GetSubscriptionError.kt)</code> holding <code>[GetSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/GetSubscriptionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[Subscription](src/main/kotlin/com/paypalserversdk/models/Subscription.kt), [GetSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/GetSubscriptionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PlanCollection&gt; listBillingPlans(ListBillingPlansRequest request)</code></summary>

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
    PlanCollection response = client.async()
            .subscriptions()
            .listBillingPlans(ListBillingPlansRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type PlanCollection
} catch (CompletionException e) {
    if (e.getCause() instanceof ListBillingPlansException) {
        ListBillingPlansException cause = (ListBillingPlansException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PlanCollection, ListBillingPlansError> result = client.async()
        .subscriptions()
        .listBillingPlansAsResult(ListBillingPlansRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ListBillingPlansException](src/main/kotlin/com/paypalserversdk/errors/ListBillingPlansError.kt)</code> holding <code>[ListBillingPlansError](src/main/kotlin/com/paypalserversdk/errors/ListBillingPlansError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PlanCollection](src/main/kotlin/com/paypalserversdk/models/PlanCollection.kt), [ListBillingPlansError](src/main/kotlin/com/paypalserversdk/errors/ListBillingPlansError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;TransactionsList&gt; listSubscriptionTransactions(ListSubscriptionTransactionsRequest request)</code></summary>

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
    TransactionsList response = client.async()
            .subscriptions()
            .listSubscriptionTransactions(ListSubscriptionTransactionsRequest.builder()
                    .id("some example string")
                    .startTime("some example string")
                    .endTime("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type TransactionsList
} catch (CompletionException e) {
    if (e.getCause() instanceof ListSubscriptionTransactionsException) {
        ListSubscriptionTransactionsException cause =
                (ListSubscriptionTransactionsException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<TransactionsList, ListSubscriptionTransactionsError> result = client.async()
        .subscriptions()
        .listSubscriptionTransactionsAsResult(ListSubscriptionTransactionsRequest.builder()
                .id("some example string")
                .startTime("some example string")
                .endTime("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ListSubscriptionTransactionsException](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionTransactionsError.kt)</code> holding <code>[ListSubscriptionTransactionsError](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionTransactionsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[TransactionsList](src/main/kotlin/com/paypalserversdk/models/TransactionsList.kt), [ListSubscriptionTransactionsError](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionTransactionsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SubscriptionCollection&gt; listSubscriptions(ListSubscriptionsRequest request)</code></summary>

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
    SubscriptionCollection response = client.async()
            .subscriptions()
            .listSubscriptions(ListSubscriptionsRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type SubscriptionCollection
} catch (CompletionException e) {
    if (e.getCause() instanceof ListSubscriptionsException) {
        ListSubscriptionsException cause = (ListSubscriptionsException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SubscriptionCollection, ListSubscriptionsError> result = client.async()
        .subscriptions()
        .listSubscriptionsAsResult(ListSubscriptionsRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ListSubscriptionsException](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionsError.kt)</code> holding <code>[ListSubscriptionsError](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionsError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SubscriptionCollection](src/main/kotlin/com/paypalserversdk/models/SubscriptionCollection.kt), [ListSubscriptionsError](src/main/kotlin/com/paypalserversdk/errors/ListSubscriptionsError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; patchBillingPlan(PatchBillingPlanRequest request)</code></summary>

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
    client.async()
            .subscriptions()
            .patchBillingPlan(PatchBillingPlanRequest.builder().id("some example string").build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof PatchBillingPlanException) {
        PatchBillingPlanException cause = (PatchBillingPlanException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, PatchBillingPlanError> result = client.async()
        .subscriptions()
        .patchBillingPlanAsResult(PatchBillingPlanRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[PatchBillingPlanException](src/main/kotlin/com/paypalserversdk/errors/PatchBillingPlanError.kt)</code> holding <code>[PatchBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/PatchBillingPlanError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [PatchBillingPlanError](src/main/kotlin/com/paypalserversdk/errors/PatchBillingPlanError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; patchSubscription(PatchSubscriptionRequest request)</code></summary>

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
    client.async()
            .subscriptions()
            .patchSubscription(PatchSubscriptionRequest.builder().id("some example string").build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof PatchSubscriptionException) {
        PatchSubscriptionException cause = (PatchSubscriptionException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, PatchSubscriptionError> result = client.async()
        .subscriptions()
        .patchSubscriptionAsResult(PatchSubscriptionRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[PatchSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/PatchSubscriptionError.kt)</code> holding <code>[PatchSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/PatchSubscriptionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [PatchSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/PatchSubscriptionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;ModifySubscriptionResponse&gt; reviseSubscription(ReviseSubscriptionRequest request)</code></summary>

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
    ModifySubscriptionResponse response = client.async()
            .subscriptions()
            .reviseSubscription(ReviseSubscriptionRequest.builder()
                    .id("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type ModifySubscriptionResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ReviseSubscriptionException) {
        ReviseSubscriptionException cause = (ReviseSubscriptionException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<ModifySubscriptionResponse, ReviseSubscriptionError> result = client.async()
        .subscriptions()
        .reviseSubscriptionAsResult(ReviseSubscriptionRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ReviseSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/ReviseSubscriptionError.kt)</code> holding <code>[ReviseSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/ReviseSubscriptionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[ModifySubscriptionResponse](src/main/kotlin/com/paypalserversdk/models/ModifySubscriptionResponse.kt), [ReviseSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/ReviseSubscriptionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; suspendSubscription(SuspendSubscriptionRequest request)</code></summary>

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
    client.async()
            .subscriptions()
            .suspendSubscription(SuspendSubscriptionRequest.builder()
                    .id("some example string")
                    .build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof SuspendSubscriptionException) {
        SuspendSubscriptionException cause = (SuspendSubscriptionException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, SuspendSubscriptionError> result = client.async()
        .subscriptions()
        .suspendSubscriptionAsResult(SuspendSubscriptionRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SuspendSubscriptionException](src/main/kotlin/com/paypalserversdk/errors/SuspendSubscriptionError.kt)</code> holding <code>[SuspendSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/SuspendSubscriptionError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [SuspendSubscriptionError](src/main/kotlin/com/paypalserversdk/errors/SuspendSubscriptionError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; updateBillingPlanPricingSchemes(UpdateBillingPlanPricingSchemesRequest request)</code></summary>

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
    client.async()
            .subscriptions()
            .updateBillingPlanPricingSchemes(UpdateBillingPlanPricingSchemesRequest.builder()
                    .id("some example string")
                    .build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof UpdateBillingPlanPricingSchemesException) {
        UpdateBillingPlanPricingSchemesException cause =
                (UpdateBillingPlanPricingSchemesException) e.getCause();
        cause.getError().subscriptionError().ifPresent(error -> {
            // TODO: Handle 'error' of type SubscriptionError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, UpdateBillingPlanPricingSchemesError> result = client.async()
        .subscriptions()
        .updateBillingPlanPricingSchemesAsResult(UpdateBillingPlanPricingSchemesRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[UpdateBillingPlanPricingSchemesException](src/main/kotlin/com/paypalserversdk/errors/UpdateBillingPlanPricingSchemesError.kt)</code> holding <code>[UpdateBillingPlanPricingSchemesError](src/main/kotlin/com/paypalserversdk/errors/UpdateBillingPlanPricingSchemesError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [UpdateBillingPlanPricingSchemesError](src/main/kotlin/com/paypalserversdk/errors/UpdateBillingPlanPricingSchemesError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncTransactionSearch

> Source: [AsyncTransactionSearch](src/main/kotlin/com/paypalserversdk/api/async/AsyncTransactionSearch.kt)

<details>
<summary><code>CompletableFuture&lt;BalancesResponse&gt; searchBalances(SearchBalancesRequest request)</code></summary>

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
    BalancesResponse response = client.async()
            .transactionSearch()
            .searchBalances(SearchBalancesRequest.builder().build())
            .join();
    // TODO: Handle 'response' of type BalancesResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof SearchBalancesException) {
        SearchBalancesException cause = (SearchBalancesException) e.getCause();
        cause.getError().defaultError().ifPresent(error -> {
            // TODO: Handle 'error' of type DefaultError
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<BalancesResponse, SearchBalancesError> result = client.async()
        .transactionSearch()
        .searchBalancesAsResult(SearchBalancesRequest.builder().build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[SearchBalancesException](src/main/kotlin/com/paypalserversdk/errors/SearchBalancesError.kt)</code> holding <code>[SearchBalancesError](src/main/kotlin/com/paypalserversdk/errors/SearchBalancesError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[BalancesResponse](src/main/kotlin/com/paypalserversdk/models/BalancesResponse.kt), [SearchBalancesError](src/main/kotlin/com/paypalserversdk/errors/SearchBalancesError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SearchResponse&gt; searchTransactions(SearchTransactionsRequest request)</code></summary>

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
    SearchResponse response = client.async()
            .transactionSearch()
            .searchTransactions(SearchTransactionsRequest.builder()
                    .startDate("some example string")
                    .endDate("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type SearchResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof RawErrorException) {
        RawErrorException cause = (RawErrorException) e.getCause();
        RawError error = cause.getError();
        // TODO: Handle 'error' of type RawError
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SearchResponse, RawError> result = client.async()
        .transactionSearch()
        .searchTransactionsAsResult(SearchTransactionsRequest.builder()
                .startDate("some example string")
                .endDate("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[RawErrorException](src/main/kotlin/com/paypalserversdk/core/exceptions/RawErrorException.kt)</code> holding <code>[RawError](src/main/kotlin/com/paypalserversdk/core/errorresponse/RawError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SearchResponse](src/main/kotlin/com/paypalserversdk/models/SearchResponse.kt), [RawError](src/main/kotlin/com/paypalserversdk/core/errorresponse/RawError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

## AsyncVault

> Source: [AsyncVault](src/main/kotlin/com/paypalserversdk/api/async/AsyncVault.kt)

<details>
<summary><code>CompletableFuture&lt;PaymentTokenResponse&gt; createPaymentToken(CreatePaymentTokenRequest request)</code></summary>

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
    PaymentTokenResponse response = client.async()
            .vault()
            .createPaymentToken(CreatePaymentTokenRequest.builder()
                    .body(PaymentTokenRequest.builder()
                            .paymentSource(PaymentTokenRequestPaymentSource.builder().build())
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type PaymentTokenResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof CreatePaymentTokenException) {
        CreatePaymentTokenException cause = (CreatePaymentTokenException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentTokenResponse, CreatePaymentTokenError> result = client.async()
        .vault()
        .createPaymentTokenAsResult(CreatePaymentTokenRequest.builder()
                .body(PaymentTokenRequest.builder()
                        .paymentSource(PaymentTokenRequestPaymentSource.builder().build())
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreatePaymentTokenException](src/main/kotlin/com/paypalserversdk/errors/CreatePaymentTokenError.kt)</code> holding <code>[CreatePaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/CreatePaymentTokenError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentTokenResponse](src/main/kotlin/com/paypalserversdk/models/PaymentTokenResponse.kt), [CreatePaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/CreatePaymentTokenError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SetupTokenResponse&gt; createSetupToken(CreateSetupTokenRequest request)</code></summary>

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
    SetupTokenResponse response = client.async()
            .vault()
            .createSetupToken(CreateSetupTokenRequest.builder()
                    .body(SetupTokenRequest.builder()
                            .paymentSource(SetupTokenRequestPaymentSource.builder().build())
                            .build())
                    .build())
            .join();
    // TODO: Handle 'response' of type SetupTokenResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof CreateSetupTokenException) {
        CreateSetupTokenException cause = (CreateSetupTokenException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SetupTokenResponse, CreateSetupTokenError> result = client.async()
        .vault()
        .createSetupTokenAsResult(CreateSetupTokenRequest.builder()
                .body(SetupTokenRequest.builder()
                        .paymentSource(SetupTokenRequestPaymentSource.builder().build())
                        .build())
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[CreateSetupTokenException](src/main/kotlin/com/paypalserversdk/errors/CreateSetupTokenError.kt)</code> holding <code>[CreateSetupTokenError](src/main/kotlin/com/paypalserversdk/errors/CreateSetupTokenError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SetupTokenResponse](src/main/kotlin/com/paypalserversdk/models/SetupTokenResponse.kt), [CreateSetupTokenError](src/main/kotlin/com/paypalserversdk/errors/CreateSetupTokenError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;Void&gt; deletePaymentToken(DeletePaymentTokenRequest request)</code></summary>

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
    client.async()
            .vault()
            .deletePaymentToken(DeletePaymentTokenRequest.builder()
                    .id("some example string")
                    .build())
            .join();
} catch (CompletionException e) {
    if (e.getCause() instanceof DeletePaymentTokenException) {
        DeletePaymentTokenException cause = (DeletePaymentTokenException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<Void, DeletePaymentTokenError> result = client.async()
        .vault()
        .deletePaymentTokenAsResult(DeletePaymentTokenRequest.builder()
                .id("some example string")
                .build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[DeletePaymentTokenException](src/main/kotlin/com/paypalserversdk/errors/DeletePaymentTokenError.kt)</code> holding <code>[DeletePaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/DeletePaymentTokenError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;Void, [DeletePaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/DeletePaymentTokenError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;PaymentTokenResponse&gt; getPaymentToken(GetPaymentTokenRequest request)</code></summary>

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
    PaymentTokenResponse response = client.async()
            .vault()
            .getPaymentToken(GetPaymentTokenRequest.builder().id("some example string").build())
            .join();
    // TODO: Handle 'response' of type PaymentTokenResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof GetPaymentTokenException) {
        GetPaymentTokenException cause = (GetPaymentTokenException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<PaymentTokenResponse, GetPaymentTokenError> result = client.async()
        .vault()
        .getPaymentTokenAsResult(GetPaymentTokenRequest.builder().id("some example string").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetPaymentTokenException](src/main/kotlin/com/paypalserversdk/errors/GetPaymentTokenError.kt)</code> holding <code>[GetPaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/GetPaymentTokenError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[PaymentTokenResponse](src/main/kotlin/com/paypalserversdk/models/PaymentTokenResponse.kt), [GetPaymentTokenError](src/main/kotlin/com/paypalserversdk/errors/GetPaymentTokenError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;SetupTokenResponse&gt; getSetupToken(GetSetupTokenRequest request)</code></summary>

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
    SetupTokenResponse response = client.async()
            .vault()
            .getSetupToken(GetSetupTokenRequest.builder().id("some example string").build())
            .join();
    // TODO: Handle 'response' of type SetupTokenResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof GetSetupTokenException) {
        GetSetupTokenException cause = (GetSetupTokenException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<SetupTokenResponse, GetSetupTokenError> result = client.async()
        .vault()
        .getSetupTokenAsResult(GetSetupTokenRequest.builder().id("some example string").build())
        .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[GetSetupTokenException](src/main/kotlin/com/paypalserversdk/errors/GetSetupTokenError.kt)</code> holding <code>[GetSetupTokenError](src/main/kotlin/com/paypalserversdk/errors/GetSetupTokenError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[SetupTokenResponse](src/main/kotlin/com/paypalserversdk/models/SetupTokenResponse.kt), [GetSetupTokenError](src/main/kotlin/com/paypalserversdk/errors/GetSetupTokenError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

<details>
<summary><code>CompletableFuture&lt;CustomerVaultPaymentTokensResponse&gt; listCustomerPaymentTokens(ListCustomerPaymentTokensRequest request)</code></summary>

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
    CustomerVaultPaymentTokensResponse response = client.async()
            .vault()
            .listCustomerPaymentTokens(ListCustomerPaymentTokensRequest.builder()
                    .customerId("some example string")
                    .build())
            .join();
    // TODO: Handle 'response' of type CustomerVaultPaymentTokensResponse
} catch (CompletionException e) {
    if (e.getCause() instanceof ListCustomerPaymentTokensException) {
        ListCustomerPaymentTokensException cause =
                (ListCustomerPaymentTokensException) e.getCause();
        cause.getError().error().ifPresent(error -> {
            // TODO: Handle 'error' of type Error
        });
    }
}
```

</dd>
</dl>

### Usage as ApiResult

<dl>
<dd>

```java
ApiResult<CustomerVaultPaymentTokensResponse, ListCustomerPaymentTokensError> result =
        client.async()
                .vault()
                .listCustomerPaymentTokensAsResult(ListCustomerPaymentTokensRequest.builder()
                        .customerId("some example string")
                        .build())
                .join();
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

**OnError**: <code>CompletionException</code> caused by <code>[ListCustomerPaymentTokensException](src/main/kotlin/com/paypalserversdk/errors/ListCustomerPaymentTokensError.kt)</code> holding <code>[ListCustomerPaymentTokensError](src/main/kotlin/com/paypalserversdk/errors/ListCustomerPaymentTokensError.kt)</code>

**As ApiResult**: <code>CompletableFuture&lt;[ApiResult](src/main/kotlin/com/paypalserversdk/core/models/ApiResult.kt)&lt;[CustomerVaultPaymentTokensResponse](src/main/kotlin/com/paypalserversdk/models/CustomerVaultPaymentTokensResponse.kt), [ListCustomerPaymentTokensError](src/main/kotlin/com/paypalserversdk/errors/ListCustomerPaymentTokensError.kt)&gt;&gt;</code>

</dd>
</dl>

</dd>
</dl>

</details>

