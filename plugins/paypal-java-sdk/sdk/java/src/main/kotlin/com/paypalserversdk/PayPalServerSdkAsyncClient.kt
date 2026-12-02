package com.paypalserversdk

import com.paypalserversdk.api.async.AsyncOrders
import com.paypalserversdk.api.async.AsyncPayments
import com.paypalserversdk.api.async.AsyncSubscriptions
import com.paypalserversdk.api.async.AsyncTransactionSearch
import com.paypalserversdk.api.async.AsyncVault
import com.paypalserversdk.core.RawClient

/**
 * You can use billing plans and subscriptions to create subscriptions that process recurring PayPal
 * payments for physical or digital goods, or services. A plan includes pricing and billing cycle
 * information that defines the amount and frequency of charge for a subscription. You can also
 * define a fixed plan, such as a $5 basic plan or a volume- or graduated-based plan with pricing
 * tiers based on the quantity purchased. For more information, see Subscriptions Overview.
 */
class PayPalServerSdkAsyncClient
internal constructor(
    private val client: PayPalServerSdkClient,
    private val rawClient: RawClient,
    private val server: Server,
    private val authSchemes: AuthSchemes,
) {

    /**
     * Use the `/orders` resource to create, update, retrieve, authorize, capture and track orders.
     */
    @get:JvmName("orders")
    val orders: AsyncOrders by lazy { AsyncOrders(rawClient, server, authSchemes) }

    /**
     * Use the `/payments` resource to authorize, capture, void authorizations, and retrieve
     * captures.
     */
    @get:JvmName("payments")
    val payments: AsyncPayments by lazy { AsyncPayments(rawClient, server, authSchemes) }

    /**
     * Use the `/subscriptions` resource to create, update, retrieve, and cancel subscriptions and
     * their associated plans.
     */
    @get:JvmName("subscriptions")
    val subscriptions: AsyncSubscriptions by lazy {
        AsyncSubscriptions(rawClient, server, authSchemes)
    }

    /**
     * Use the `/transactions` resource to list transactions and the `/balances` resource to list
     * balances.
     */
    @get:JvmName("transactionSearch")
    val transactionSearch: AsyncTransactionSearch by lazy {
        AsyncTransactionSearch(rawClient, server, authSchemes)
    }

    /** Use the `/vault` resource to create, retrieve, and delete payment and setup tokens. */
    @get:JvmName("vault")
    val vault: AsyncVault by lazy { AsyncVault(rawClient, server, authSchemes) }

    fun sync(): PayPalServerSdkClient = client
}
