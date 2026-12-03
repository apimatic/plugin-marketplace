package com.chemicalinsightsapisciapi.models

import com.chemicalinsightsapisciapi.core.json.DelegatingSerializer
import com.chemicalinsightsapisciapi.core.json.JsonSerializable
import com.chemicalinsightsapisciapi.core.json.SdkJson
import java.time.LocalDate
import java.util.Objects
import kotlinx.serialization.Contextual
import kotlinx.serialization.KeepGeneratedSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable(with = CollectionChemicalIntegrateResponse.Serializer::class)
@KeepGeneratedSerializer
class CollectionChemicalIntegrateResponse
private constructor(
    @SerialName("chemicalId") @get:JvmName("chemicalId") val chemicalId: Int? = null,
    @SerialName("pubchemCid") @get:JvmName("pubchemCid") val pubchemCid: Int? = null,
    @SerialName("cichemId") @get:JvmName("cichemId") val cichemId: String? = null,
    @SerialName("dtxsid") @get:JvmName("dtxsid") val dtxsid: String? = null,
    @SerialName("primaryName") @get:JvmName("primaryName") val primaryName: String? = null,
    @SerialName("casrn") @get:JvmName("casrn") val casrn: String? = null,
    @SerialName("systematicName") @get:JvmName("systematicName") val systematicName: String? = null,
    @SerialName("inchikey") @get:JvmName("inchikey") val inchikey: String? = null,
    @SerialName("smiles") @get:JvmName("smiles") val smiles: String? = null,
    @SerialName("qcLevelName") @get:JvmName("qcLevelName") val qcLevelName: String? = null,
    @SerialName("qcLevelDescription")
    @get:JvmName("qcLevelDescription")
    val qcLevelDescription: String? = null,
    @SerialName("exportDate")
    @get:JvmName("exportDate")
    val exportDate: @Contextual LocalDate? = null,
    @SerialName("dataVersion") @get:JvmName("dataVersion") val dataVersion: String? = null,
) : JsonSerializable {

    interface FinalStage {
        fun chemicalId(chemicalId: Int?): FinalStage

        fun pubchemCid(pubchemCid: Int?): FinalStage

        fun cichemId(cichemId: String?): FinalStage

        fun dtxsid(dtxsid: String?): FinalStage

        fun primaryName(primaryName: String?): FinalStage

        fun casrn(casrn: String?): FinalStage

        fun systematicName(systematicName: String?): FinalStage

        fun inchikey(inchikey: String?): FinalStage

        fun smiles(smiles: String?): FinalStage

        fun qcLevelName(qcLevelName: String?): FinalStage

        fun qcLevelDescription(qcLevelDescription: String?): FinalStage

        fun exportDate(exportDate: LocalDate?): FinalStage

        fun dataVersion(dataVersion: String?): FinalStage

        fun build(): CollectionChemicalIntegrateResponse
    }

    private class Builder : FinalStage {
        private var chemicalId: Int? = null
        private var pubchemCid: Int? = null
        private var cichemId: String? = null
        private var dtxsid: String? = null
        private var primaryName: String? = null
        private var casrn: String? = null
        private var systematicName: String? = null
        private var inchikey: String? = null
        private var smiles: String? = null
        private var qcLevelName: String? = null
        private var qcLevelDescription: String? = null
        private var exportDate: LocalDate? = null
        private var dataVersion: String? = null

        constructor()

        constructor(from: CollectionChemicalIntegrateResponse) {
            chemicalId = from.chemicalId
            pubchemCid = from.pubchemCid
            cichemId = from.cichemId
            dtxsid = from.dtxsid
            primaryName = from.primaryName
            casrn = from.casrn
            systematicName = from.systematicName
            inchikey = from.inchikey
            smiles = from.smiles
            qcLevelName = from.qcLevelName
            qcLevelDescription = from.qcLevelDescription
            exportDate = from.exportDate
            dataVersion = from.dataVersion
        }

        override fun chemicalId(chemicalId: Int?): Builder = apply { this.chemicalId = chemicalId }

        override fun pubchemCid(pubchemCid: Int?): Builder = apply { this.pubchemCid = pubchemCid }

        override fun cichemId(cichemId: String?): Builder = apply { this.cichemId = cichemId }

        override fun dtxsid(dtxsid: String?): Builder = apply { this.dtxsid = dtxsid }

        override fun primaryName(primaryName: String?): Builder = apply {
            this.primaryName = primaryName
        }

        override fun casrn(casrn: String?): Builder = apply { this.casrn = casrn }

        override fun systematicName(systematicName: String?): Builder = apply {
            this.systematicName = systematicName
        }

        override fun inchikey(inchikey: String?): Builder = apply { this.inchikey = inchikey }

        override fun smiles(smiles: String?): Builder = apply { this.smiles = smiles }

        override fun qcLevelName(qcLevelName: String?): Builder = apply {
            this.qcLevelName = qcLevelName
        }

        override fun qcLevelDescription(qcLevelDescription: String?): Builder = apply {
            this.qcLevelDescription = qcLevelDescription
        }

        override fun exportDate(exportDate: LocalDate?): Builder = apply {
            this.exportDate = exportDate
        }

        override fun dataVersion(dataVersion: String?): Builder = apply {
            this.dataVersion = dataVersion
        }

        override fun build(): CollectionChemicalIntegrateResponse =
            CollectionChemicalIntegrateResponse(
                chemicalId = chemicalId,
                pubchemCid = pubchemCid,
                cichemId = cichemId,
                dtxsid = dtxsid,
                primaryName = primaryName,
                casrn = casrn,
                systematicName = systematicName,
                inchikey = inchikey,
                smiles = smiles,
                qcLevelName = qcLevelName,
                qcLevelDescription = qcLevelDescription,
                exportDate = exportDate,
                dataVersion = dataVersion,
            )
    }

    fun toBuilder(): FinalStage = Builder(this)

    override fun equals(other: Any?): Boolean =
        this === other ||
            (other is CollectionChemicalIntegrateResponse &&
                chemicalId == other.chemicalId &&
                pubchemCid == other.pubchemCid &&
                cichemId == other.cichemId &&
                dtxsid == other.dtxsid &&
                primaryName == other.primaryName &&
                casrn == other.casrn &&
                systematicName == other.systematicName &&
                inchikey == other.inchikey &&
                smiles == other.smiles &&
                qcLevelName == other.qcLevelName &&
                qcLevelDescription == other.qcLevelDescription &&
                exportDate == other.exportDate &&
                dataVersion == other.dataVersion)

    override fun hashCode(): Int =
        Objects.hash(
            chemicalId,
            pubchemCid,
            cichemId,
            dtxsid,
            primaryName,
            casrn,
            systematicName,
            inchikey,
            smiles,
            qcLevelName,
            qcLevelDescription,
            exportDate,
            dataVersion,
        )

    override fun toString(): String =
        "CollectionChemicalIntegrateResponse{chemicalId=$chemicalId, pubchemCid=$pubchemCid, cichemId=$cichemId, dtxsid=$dtxsid, primaryName=$primaryName, casrn=$casrn, systematicName=$systematicName, inchikey=$inchikey, smiles=$smiles, qcLevelName=$qcLevelName, qcLevelDescription=$qcLevelDescription, exportDate=$exportDate, dataVersion=$dataVersion}"

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        DelegatingSerializer<CollectionChemicalIntegrateResponse>(
            generatedSerializer(),
            { generated -> generated.toBuilder().build() },
        )

    companion object {
        @JvmStatic fun builder(): FinalStage = Builder()
    }
}
