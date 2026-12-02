package com.paypalserversdk

import com.paypalserversdk.api.Orders
import com.paypalserversdk.api.Payments
import com.paypalserversdk.api.Subscriptions
import com.paypalserversdk.api.TransactionSearch
import com.paypalserversdk.api.Vault
import com.paypalserversdk.core.HeadersFactory
import com.paypalserversdk.core.QueryParameterFactory
import com.paypalserversdk.core.RawClient
import com.paypalserversdk.core.TemplateParameterFactory
import com.paypalserversdk.core.UriFactory
import com.paypalserversdk.core.auth.oauth2.OAuth2ClientCredentials
import com.paypalserversdk.core.http.ConfiguredHttpClient
import com.paypalserversdk.core.http.HttpClient
import com.paypalserversdk.core.retry.RetryConfiguration
import java.time.Clock
import java.time.Duration

/**
 * You can use billing plans and subscriptions to create subscriptions that process recurring PayPal
 * payments for physical or digital goods, or services. A plan includes pricing and billing cycle
 * information that defines the amount and frequency of charge for a subscription. You can also
 * define a fixed plan, such as a $5 basic plan or a volume- or graduated-based plan with pricing
 * tiers based on the quantity purchased. For more information, see Subscriptions Overview.
 */
class PayPalServerSdkClient private constructor(configuration: ClientConfiguration) :
    AutoCloseable {

    private val rawClient: RawClient
    private val server: Server
    private val authSchemes: AuthSchemes

    init {
        val uriFactory = UriFactory(TemplateParameterFactory(), QueryParameterFactory())
        val configuredHttpClient =
            ConfiguredHttpClient.create(
                configuration.httpClient,
                configuration.okHttpClient,
                configuration.idleTimeout,
                configuration.retry.timeout,
            )
        rawClient =
            RawClient(
                configuredHttpClient,
                uriFactory,
                HeadersFactory(),
                configuration.retry,
                configuration.clock,
            )
        server = Server(configuration.serverConfiguration)
        authSchemes = AuthSchemes(configuration, server, rawClient)
    }

    /**
     * Use the `/orders` resource to create, update, retrieve, authorize, capture and track orders.
     */
    @get:JvmName("orders") val orders: Orders by lazy { Orders(rawClient, server, authSchemes) }

    /**
     * Use the `/payments` resource to authorize, capture, void authorizations, and retrieve
     * captures.
     */
    @get:JvmName("payments")
    val payments: Payments by lazy { Payments(rawClient, server, authSchemes) }

    /**
     * Use the `/subscriptions` resource to create, update, retrieve, and cancel subscriptions and
     * their associated plans.
     */
    @get:JvmName("subscriptions")
    val subscriptions: Subscriptions by lazy { Subscriptions(rawClient, server, authSchemes) }

    /**
     * Use the `/transactions` resource to list transactions and the `/balances` resource to list
     * balances.
     */
    @get:JvmName("transactionSearch")
    val transactionSearch: TransactionSearch by lazy {
        TransactionSearch(rawClient, server, authSchemes)
    }

    /** Use the `/vault` resource to create, retrieve, and delete payment and setup tokens. */
    @get:JvmName("vault") val vault: Vault by lazy { Vault(rawClient, server, authSchemes) }

    @get:JvmName("async")
    val async: PayPalServerSdkAsyncClient by lazy {
        PayPalServerSdkAsyncClient(this, rawClient, server, authSchemes)
    }

    override fun close(): Unit = rawClient.close()

    class Builder {
        private val configuration = ClientConfiguration.builder()

        fun serverConfiguration(serverConfiguration: ServerConfiguration): Builder = apply {
            configuration.serverConfiguration(serverConfiguration)
        }

        fun httpClient(httpClient: HttpClient): Builder = apply {
            configuration.httpClient(httpClient)
        }

        fun httpClient(httpClient: okhttp3.OkHttpClient): Builder = apply {
            configuration.httpClient(httpClient)
        }

        fun clock(clock: Clock): Builder = apply { configuration.clock(clock) }

        fun retry(retry: RetryConfiguration): Builder = apply { configuration.retry(retry) }

        fun idleTimeout(idleTimeout: Duration): Builder = apply {
            configuration.idleTimeout(idleTimeout)
        }

        /** Oauth 2.0 authentication */
        fun oauth2(oauth2: OAuth2ClientCredentials): Builder = apply {
            configuration.oauth2(oauth2)
        }

        fun build(): PayPalServerSdkClient = PayPalServerSdkClient(configuration.build())
    }

    companion object {
        @JvmStatic fun builder(): Builder = Builder()
    }
}
