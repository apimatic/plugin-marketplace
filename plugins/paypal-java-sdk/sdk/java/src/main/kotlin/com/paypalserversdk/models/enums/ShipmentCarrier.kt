package com.paypalserversdk.models.enums

import com.paypalserversdk.core.enums.StringEnum
import com.paypalserversdk.core.enums.StringEnumSerializer
import com.paypalserversdk.core.json.JsonSerializable
import com.paypalserversdk.core.json.SdkJson
import java.util.Collections
import java.util.Optional
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

/**
 * The carrier for the shipment. Some carriers have a global version as well as local subsidiaries.
 * The subsidiaries are repeated over many countries and might also have an entry in the global
 * list. Choose the carrier for your country. If the carrier is not available for your country,
 * choose the global version of the carrier. If your carrier name is not in the list, set `carrier`
 * to `OTHER` and set carrier name in `carrier_name_other`. For allowed values, see Carriers. Open:
 * a value this SDK was not generated with reads as an instance whose `known()` is `Known._UNKNOWN`
 * and whose `value` keeps the wire text, and writes back unchanged.
 */
@Serializable(with = ShipmentCarrier.Serializer::class)
class ShipmentCarrier private constructor(value: String, private val knownValue: Known) :
    StringEnum(value, knownValue != Known._UNKNOWN), JsonSerializable {

    /** One member per constant in spec order, plus `_UNKNOWN`: the key for `switch` and `when`. */
    enum class Known {
        /** DPD Russia. */
        DPD_RU,
        /** Bulgarian Posts. */
        BG_BULGARIAN_POST,
        /** Koreapost (www.koreapost.go.kr). */
        KR_KOREA_POST,
        /** Courier IT. */
        ZA_COURIERIT,
        /** DPD France (formerly exapaq). */
        FR_EXAPAQ,
        /** Emirates Post. */
        ARE_EMIRATES_POST,
        /** GAC. */
        GAC,
        /** Geis CZ. */
        GEIS,
        /** SF Express. */
        SF_EX,
        /** Pago Logistics. */
        PAGO,
        /** MyHermes UK. */
        MYHERMES,
        /** Diamond Eurogistics Limited. */
        DIAMOND_EUROGISTICS,
        /** Corporate Couriers. */
        CORPORATECOURIERS_WEBHOOK,
        /** Bond courier. */
        BOND,
        /** Omni Parcel. */
        OMNIPARCEL,
        /** Slovenska pošta. */
        SK_POSTA,
        /** purolator. */
        PUROLATOR,
        /** Mena 360 (Fetchr). */
        FETCHR_WEBHOOK,
        /** TDG – The Delivery Group. */
        THEDELIVERYGROUP,
        /** Cello Square. */
        CELLO_SQUARE,
        /** TONDA GLOBAL. */
        TARRIVE,
        /** MDS Collivery Pty (Ltd). */
        COLLIVERY,
        /** Mainfreight. */
        MAINFREIGHT,
        /** First Flight Couriers. */
        IND_FIRSTFLIGHT,
        /** ACS Worldwide Express. */
        ACSWORLDWIDE,
        /** Amstan Logistics. */
        AMSTAN,
        /** OkayParcel. */
        OKAYPARCEL,
        /** Envialia Reference. */
        ENVIALIA_REFERENCE,
        /** Seur Spain. */
        SEUR_ES,
        /** Continental. */
        CONTINENTAL,
        /** FDSEXPRESS. */
        FDSEXPRESS,
        /** Swiship UK. */
        AMAZON_FBA_SWISHIP,
        /** Wyngs. */
        WYNGS,
        /** DHL Active Tracing. */
        DHL_ACTIVE_TRACING,
        /** Zyllem. */
        ZYLLEM,
        /** Ruston. */
        RUSTON,
        /** Xpost.ph. */
        XPOST,
        /** correos Express (www.correos.es). */
        CORREOS_ES,
        /** DHL France (www.dhl.com). */
        DHL_FR,
        /** Pan-Asia International. */
        PAN_ASIA,
        /** BRT couriers Italy (www.brt.it). */
        BRT_IT,
        /** SRE Korea (www.srekorea.co.kr). */
        SRE_KOREA,
        /** Spee-Dee Delivery. */
        SPEEDEE,
        /** TNT UK Limited (www.tnt.com). */
        TNT_UK,
        /** Venipak. */
        VENIPAK,
        /** SHREE NANDAN COURIER. */
        SHREENANDANCOURIER,
        /** Croshot. */
        CROSHOT,
        /** NIpost (www.nipost.gov.ng). */
        NIPOST_NG,
        /** ePost Global. */
        EPST_GLBL,
        /** Newgistics. */
        NEWGISTICS,
        /** Post of Slovenia. */
        POST_SLOVENIA,
        /** Jersey Post. */
        JERSEY_POST,
        /** Bombino Express Pvt. */
        BOMBINOEXP,
        /** WMG Delivery. */
        WMG,
        /** XQ Express. */
        XQ_EXPRESS,
        /** Furdeco. */
        FURDECO,
        /** LHT Express. */
        LHT_EXPRESS,
        /** South African Post Office. */
        SOUTH_AFRICAN_POST_OFFICE,
        /** SPOTON Logistics Pvt Ltd. */
        SPOTON,
        /** Dimerco Express Group. */
        DIMERCO,
        /** cyprus post. */
        CYPRUS_POST_CYP,
        /** AB Custom Group. */
        ABCUSTOM,
        /** deliverE. */
        IND_DELIVREE,
        /** Best Express. */
        CN_BESTEXPRESS,
        /** DX (SFTP). */
        DX_SFTP,
        /** PICK UPP. */
        PICKUPP_MYS,
        /** FMX. */
        FMX,
        /** Hellmann Worldwide Logistics. */
        HELLMANN,
        /** Ship It Asia. */
        SHIP_IT_ASIA,
        /** Kerry eCommerce. */
        KERRY_ECOMMERCE,
        /** Frete Rapido. */
        FRETERAPIDO,
        /** Pitney Bowes. */
        PITNEY_BOWES,
        /** Xpressen courier. */
        XPRESSEN_DK,
        /** Spanish Seur API. */
        SEUR_SP_API,
        /** DELIVERYONTIME LOGISTICS PVT LTD. */
        DELIVERYONTIME,
        /** JINSUNG TRADING. */
        JINSUNG,
        /** Trans Kargo Internasional. */
        TRANS_KARGO,
        /** Swiship DE. */
        SWISHIP_DE,
        /** Ivoy courier. */
        IVOY_WEBHOOK,
        /** Airmee couriers. */
        AIRMEE_WEBHOOK,
        /** dhl benelux. */
        DHL_BENELUX,
        /** FirstMile. */
        FIRSTMILE,
        /** Fastway Ireland. */
        FASTWAY_IR,
        /** Hua Han Logistics. */
        HH_EXP,
        /** Mypostonline. */
        MYS_MYPOST_ONLINE,
        /** THT Netherland. */
        TNT_NL,
        /** TIPSA courier. */
        TIPSA,
        /** TAQBIN Malaysia. */
        TAQBIN_MY,
        /** KGM Hub. */
        KGMHUB,
        /** Internet Express. */
        INTEXPRESS,
        /** Overseas Express. */
        OVERSE_EXP,
        /** One click delivery services. */
        ONECLICK,
        /** Roadbull Logistics. */
        ROADRUNNER_FREIGHT,
        /** GLS Croatia. */
        GLS_CROTIA,
        /** MRW courier. */
        MRW_FTP,
        /** Blue Express. */
        BLUEX,
        /** Daylight Transport. */
        DYLT,
        /** DPD Ireland. */
        DPD_IR,
        /** Sin Global Express. */
        SIN_GLBL,
        /** Tuffnells Parcels Express- Reference. */
        TUFFNELLS_REFERENCE,
        /** CJ Packet. */
        CJPACKET,
        /** Milkman courier. */
        MILKMAN,
        /** ASIGNA courier. */
        ASIGNA,
        /** One World Express. */
        ONEWORLDEXPRESS,
        /** RoyalShipments. */
        ROYAL_MAIL,
        /** Viaxpress. */
        VIA_EXPRESS,
        /** TIG Freight. */
        TIGFREIGHT,
        /** ZTO Express. */
        ZTO_EXPRESS,
        /** 2GO Courier. */
        TWO_GO,
        /** IML courier. */
        IML,
        /** Intel-Valley Supply chain (ShenZhen) Co. Ltd. */
        INTEL_VALLEY,
        /** EFS (E-commerce Fulfillment Service). */
        EFS,
        /** UK mail (ukmail.com). */
        UK_UK_MAIL,
        /** RAM courier. */
        RAM,
        /** Allied Express. */
        ALLIEDEXPRESS,
        /** APC overnight (apc-overnight.com). */
        APC_OVERNIGHT,
        /** Shippit. */
        SHIPPIT,
        /** TFM Xpress. */
        TFM,
        /** M Xpress Sdn Bhd. */
        M_XPRESS,
        /** Haidaibao (BOX). */
        HDB_BOX,
        /** Clevy Links. */
        CLEVY_LINKS,
        /** Beone Logistics. */
        IBEONE,
        /** Fiege Netherlands. */
        FIEGE_NL,
        /** KWE Global. */
        KWE_GLOBAL,
        /** CTC Express. */
        CTC_EXPRESS,
        /** Amazon Shipping. */
        AMAZON,
        /** Morelink. */
        MORE_LINK,
        /** JX courier. */
        JX,
        /** Easy Mail. */
        EASY_MAIL,
        /** A Duie Pyle. */
        ADUIEPYLE,
        /** Panther. */
        GB_PANTHER,
        /** Expresssale. */
        EXPRESSSALE,
        /** Detrack. */
        SG_DETRACK,
        /** Trunkrs courier. */
        TRUNKRS_WEBHOOK,
        /** Matdespatch. */
        MATDESPATCH,
        /** GLS Logistic Systems Canada Ltd./Dicom. */
        DICOM,
        /** MBW Courier Inc.. */
        MBW,
        /** Cambodia Post. */
        KHM_CAMBODIA_POST,
        /** Sinotrans. */
        SINOTRANS,
        /** BRT Bartolini(Parcel ID). */
        BRT_IT_PARCELID,
        /** DHL Supply Chain APAC. */
        DHL_SUPPLY_CHAIN,
        /** DHL Poland. */
        DHL_PL,
        /** TopYou. */
        TOPYOU,
        /** PAL Express Limited. */
        PALEXPRESS,
        /** dhl Singapore. */
        DHL_SG,
        /** WeDo Logistics. */
        CN_WEDO,
        /** Fulfillme. */
        FULFILLME,
        /** DPD delistrack. */
        DPD_DELISTRACK,
        /** UPS Reference. */
        UPS_REFERENCE,
        /** Caribou. */
        CARIBOU,
        /** Locus courier. */
        LOCUS_WEBHOOK,
        /** DSV courier. */
        DSV,
        /** P2P TrakPak. */
        P2_P_TRC,
        /** Direct Parcels. */
        DIRECTPARCELS,
        /** Nova Poshta (International). */
        NOVA_POSHTA_INT,
        /** FedEx® Poland Domestic. */
        FEDEX_POLAND,
        /** JCEX courier. */
        CN_JCEX,
        /** FAR international. */
        FAR_INTERNATIONAL,
        /** IDEX courier. */
        IDEXPRESS,
        /** GANGBAO Supplychain. */
        GANGBAO,
        /** Neway Transport. */
        NEWAY,
        /** PostNL International. */
        POSTNL_INT_3_S,
        /** RPX Indonesia. */
        RPX_ID,
        /** Designer Transport. */
        DESIGNERTRANSPORT_WEBHOOK,
        /** GLS Slovenia. */
        GLS_SLOVEN,
        /** Parcelled.in. */
        PARCELLED_IN,
        /** GSI EXPRESS. */
        GSI_EXPRESS,
        /** Con-way Freight. */
        CON_WAY,
        /** Brouwer Transport en Logistiek. */
        BROUWER_TRANSPORT,
        /** Captain Express International. */
        CPEX,
        /** Israel Post. */
        ISRAEL_POST,
        /** DTDC India. */
        DTDC_IN,
        /** PTT Post. */
        PTT_POST,
        /** Ximex Delivery Express. */
        XDE_WEBHOOK,
        /** Tolos courier. */
        TOLOS,
        /** Giao hàng nhanh. */
        GIAO_HANG,
        /** Geodis E-space. */
        GEODIS_ESPACE,
        /** Magyar Post. */
        MAGYAR_HU,
        /** DoorDash. */
        DOORDASH_WEBHOOK,
        /** Tiki shipment. */
        TIKI_ID,
        /** CJ Logistics International(Hong Kong). */
        CJ_HK_INTERNATIONAL,
        /** Star Track Express. */
        STAR_TRACK_EXPRESS,
        /** Helthjem. */
        HELTHJEM,
        /** SF International. */
        SFB2_C,
        /** Freightquote by C.H. Robinson. */
        FREIGHTQUOTE,
        /** Landmark Global Reference. */
        LANDMARK_GLOBAL_REFERENCE,
        /** Parcel2Go. */
        PARCEL2_GO,
        /** Delnext. */
        DELNEXT,
        /** Red Carpet Logistics. */
        RCL,
        /** CGS Express. */
        CGS_EXPRESS,
        /** Hongkong Post (www.hongkongpost.hk). */
        HK_POST,
        /** SAP EXPRESS. */
        SAP_EXPRESS,
        /** Parcel Post Singapore. */
        PARCELPOST_SG,
        /** HermesWorld UK. */
        HERMES,
        /** Safexpress. */
        IND_SAFEEXPRESS,
        /** Tophatter Express. */
        TOPHATTEREXPRESS,
        /** PT MGLOBAL LOGISTICS INDONESIA. */
        MGLOBAL,
        /** Averitt Express. */
        AVERITT,
        /** leader. */
        LEADER,
        /** 2ebox courier. */
        _2_EBOX,
        /** Singapore Speedpost. */
        SG_SPEEDPOST,
        /** DB Schenker (www.dbschenker.com). */
        DBSCHENKER_SE,
        /** Israel Post Domestic. */
        ISR_POST_DOMESTIC,
        /** Best Way Parcel. */
        BESTWAYPARCEL,
        /** asendia_de. */
        ASENDIA_DE,
        /** nightline_uk. */
        NIGHTLINE_UK,
        /** taqbin_sg. */
        TAQBIN_SG,
        /** TCK Express. */
        TCK_EXPRESS,
        /** Endeavour Delivery. */
        ENDEAVOUR_DELIVERY,
        /** Nanjing Woyuan. */
        NANJINGWOYUAN,
        /** Heppner France. */
        HEPPNER_FR,
        /** EMPS Express. */
        EMPS_CN,
        /** Fonsen Logistics. */
        FONSEN,
        /** Pickrr. */
        PICKRR,
        /** APC Overnight Consignment. */
        APC_OVERNIGHT_CONNUM,
        /** Star Track Next Flight. */
        STAR_TRACK_NEXT_FLIGHT,
        /** Shanghai Aqrum Chemical Logistics Co.Ltd. */
        DAJIN,
        /** UPS Freight. */
        UPS_FREIGHT,
        /** Posta Plus. */
        POSTA_PLUS,
        /** CEVA LOGISTICS. */
        CEVA,
        /** ANSERX courier. */
        ANSERX,
        /** JS EXPRESS. */
        JS_EXPRESS,
        /** padtf.com. */
        PADTF,
        /** UPS Mail Innovations. */
        UPS_MAIL_INNOVATIONS,
        /** Sunyou Post. */
        SYPOST,
        /** Amazon Shipping + Amazon MCF. */
        AMAZON_SHIP_MCF,
        /** Yusen Logistics. */
        YUSEN,
        /** Bring. */
        BRING,
        /** SDA Italy. */
        SDA_IT,
        /** GBA Services Ltd. */
        GBA,
        /** Newegg Express. */
        NEWEGGEXPRESS,
        /** Speed Couriers. */
        SPEEDCOURIERS_GR,
        /** forrun Pvt Ltd (Arpatech Venture). */
        FORRUN,
        /** Pickupp. */
        PICKUP,
        /** ECMS International Logistics Co.. */
        ECMS,
        /** Intelipost (TMS for LATAM). */
        INTELIPOST,
        /** Flash Express. */
        FLASHEXPRESS,
        /** STO Express. */
        CN_STO,
        /** SEKO Worldwide. */
        SEKO_SFTP,
        /** Home Delivery Solutions Ltd. */
        HOME_DELIVERY_SOLUTIONS,
        /** DPD Hungary. */
        DPD_HGRY,
        /** Kerry Express (Vietnam) Co Ltd. */
        KERRYTTC_VN,
        /** Joying Box. */
        JOYING_BOX,
        /** Total Express. */
        TOTAL_EXPRESS,
        /** ZJS International. */
        ZJS_EXPRESS,
        /** STARKEN couriers. */
        STARKEN,
        /** DemandShip. */
        DEMANDSHIP,
        /** DPEX. */
        CN_DPEX,
        /** AuPost China. */
        AUPOST_CN,
        /** Logisters. */
        LOGISTERS,
        /** Global Post. */
        GOGLOBALPOST,
        /** GLS Czech Republic. */
        GLS_CZ,
        /** Paack courier. */
        PAACK_WEBHOOK,
        /** Grab courier. */
        GRAB_WEBHOOK,
        /** Parcelpoint. */
        PARCELPOINT,
        /** iCumulus. */
        ICUMULUS,
        /** DAI Post. */
        DAIGLOBALTRACK,
        /** i-parcel. */
        GLOBAL_IPARCEL,
        /** Yurtici Kargo. */
        YURTICI_KARGO,
        /** PayPal Package. */
        CN_PAYPAL_PACKAGE,
        /** Parcel To Post. */
        PARCEL_2_POST,
        /** GLS Italy. */
        GLS_IT,
        /** PIL Logistics (China) Co.. */
        PIL_LOGISTICS,
        /** Heppner Internationale Spedition GmbH & Co.. */
        HEPPNER,
        /** Go!Express and logistics. */
        GENERAL_OVERNIGHT,
        /** Happy 2ThePoint. */
        HAPPY2_POINT,
        /** Chit Chats. */
        CHITCHATS,
        /** Smooth Couriers. */
        SMOOTH,
        /** CL E-Logistics Solutions Limited. */
        CLE_LOGISTICS,
        /** Fiege Logistics. */
        FIEGE,
        /** M&X cargo. */
        MX_CARGO,
        /** Ziing Final Mile Inc. */
        ZIINGFINALMILE,
        /** Dayton Freight. */
        DAYTON_FREIGHT,
        /** TCS courier. */
        TCS,
        /** AEX Group. */
        AEX,
        /** Hermes Germany. */
        HERMES_DE,
        /** Routific. */
        ROUTIFIC_WEBHOOK,
        /** Globavend. */
        GLOBAVEND,
        /** CJ Logistics International. */
        CJ_LOGISTICS,
        /** The Pallet Network. */
        PALLET_NETWORK,
        /** RAF Philippines. */
        RAF_PH,
        /** XDP Express. */
        UK_XDP,
        /** Paper Express. */
        PAPER_EXPRESS,
        /** La Poste. */
        LA_POSTE_SUIVI,
        /** Paquetexpress. */
        PAQUETEXPRESS,
        /** liefery. */
        LIEFERY,
        /** Streck Transport. */
        STRECK_TRANSPORT,
        /** Pony express. */
        PONY_EXPRESS,
        /** Always Express. */
        ALWAYS_EXPRESS,
        /** GBS-Broker. */
        GBS_BROKER,
        /** City-Link Express. */
        CITYLINK_MY,
        /** ALLJOY SUPPLY CHAIN. */
        ALLJOY,
        /** yodel. */
        YODEL,
        /** Yodel Direct. */
        YODEL_DIR,
        /** STONE3PL. */
        STONE3_PL,
        /** ParcelPal. */
        PARCELPAL_WEBHOOK,
        /** DHL eCommerce Asia (API). */
        DHL_ECOMERCE_ASA,
        /** J&T Express Singapore. */
        SIMPLYPOST,
        /** Kua Yue Express. */
        KY_EXPRESS,
        /** shenzhen 1st International Logistics(Group)Co. */
        SHENZHEN,
        /** LaserShip. */
        US_LASERSHIP,
        /** ucexpress. */
        UC_EXPRE,
        /** DIDADI Logistics tech. */
        DIDADI,
        /** CJ Korea Express. */
        CJ_KR,
        /** DB Schenker B2B. */
        DBSCHENKER_B2_B,
        /** MXE Express. */
        MXE,
        /** CAE Delivers. */
        CAE_DELIVERS,
        /** PFC Express. */
        PFCEXPRESS,
        /** Whistl. */
        WHISTL,
        /** WePost Sdn Bhd. */
        WEPOST,
        /** DHL parcel Spain(www.dhl.com). */
        DHL_PARCEL_ES,
        /** DD Express Courier. */
        DDEXPRESS,
        /** Aramex Australia (formerly Fastway AU). */
        ARAMEX_AU,
        /** Bneed courier. */
        BNEED,
        /** Kerry Express Hong Kong. */
        HK_TGX,
        /** Latvijas Pasts. */
        LATVIJAS_PASTS,
        /** ViaEurope. */
        VIAEUROPE,
        /** Correo Uruguayo. */
        CORREO_UY,
        /** Chronopost france (www.chronopost.fr). */
        CHRONOPOST_FR,
        /** J-Net. */
        J_NET,
        /** 6ls.com. */
        _6_LS,
        /** Belpost. */
        BLR_BELPOST,
        /** BirdSystem. */
        BIRDSYSTEM,
        /** DobroPost. */
        DOBROPOST,
        /** Wahana express (www.wahana.com). */
        WAHANA_ID,
        /** Weaship. */
        WEASHIP,
        /** Sonic Transportation & Logistics. */
        SONICTL,
        /** Shenzhen Jinghuada Logistics Co.. */
        KWT,
        /** AFL LOGISTICS. */
        AFLLOG_FTP,
        /** SkyNet Worldwide Express. */
        SKYNET_WORLDWIDE,
        /** Nova Poshta (novaposhta.ua). */
        NOVA_POSHTA,
        /** Seino. */
        SEINO,
        /** SZENDEX. */
        SZENDEX,
        /** Bpost international. */
        BPOST_INT,
        /** DB Schenker Sweden. */
        DBSCHENKER_SV,
        /** AO Deutschland. */
        AO_DEUTSCHLAND,
        /** EU Fleet Solutions. */
        EU_FLEET_SOLUTIONS,
        /** PCF Final Mile. */
        PCFCORP,
        /** Link Bridge(BeiJing)international logistics co.. */
        LINKBRIDGE,
        /** PT Prima Multi Cipta. */
        PRIMAMULTICIPTA,
        /** Urbanfox. */
        COUREX,
        /** Zajil Express Company. */
        ZAJIL_EXPRESS,
        /** CollectCo. */
        COLLECTCO,
        /** J&T EXPRESS MALAYSIA. */
        JTEXPRESS,
        /** FedEx® UK. */
        FEDEX_UK,
        /** uShip courier. */
        USHIP,
        /** PIXSELL LOGISTICS. */
        PIXSELL,
        /** Shiptor. */
        SHIPTOR,
        /** CDEK courier. */
        CDEK,
        /** ViettelPost. */
        VNM_VIETTELPOST,
        /** CJ Century. */
        CJ_CENTURY,
        /** GSO(GLS-USA). */
        GSO,
        /** VIWO IoT. */
        VIWO,
        /** SKYBOX. */
        SKYBOX,
        /** Kerry TJ Logistics. */
        KERRYTJ,
        /** Nhat Tin Logistics. */
        NTLOGISTICS_VN,
        /** lightning monkey. */
        SDH_SCM,
        /** Zinc courier. */
        ZINC,
        /** DPE South Africa. */
        DPE_SOUTH_AFRC,
        /** Czech Post. */
        CESKA_CZ,
        /** ACS Courier. */
        ACS_GR,
        /** DealerSend. */
        DEALERSEND,
        /** Jocom. */
        JOCOM,
        /** CSE courier. */
        CSE,
        /** TForce Final Mile. */
        TFORCE_FINALMILE,
        /** ShipGate. */
        SHIP_GATE,
        /** SHIPTER. */
        SHIPTER,
        /** National Sameday. */
        NATIONAL_SAMEDAY,
        /** YunExpress. */
        YUNEXPRESS,
        /** AliExpress Standard Shipping. */
        CAINIAO,
        /** DMSMatrix. */
        DMS_MATRIX,
        /** Directlog (www.directlog.com.br). */
        DIRECTLOG,
        /** Asendia USA. */
        ASENDIA_US,
        /** 3JMS Logistics. */
        _3_JMSLOGISTICS,
        /** LICCARDI EXPRESS COURIER. */
        LICCARDI_EXPRESS,
        /** SkyPostal. */
        SKY_POSTAL,
        /** cnwangtong. */
        CNWANGTONG,
        /** ostnord denmark. */
        POSTNORD_LOGISTICS_DK,
        /** Logistika. */
        LOGISTIKA,
        /** Celeritas Transporte. */
        CELERITAS,
        /** Pressio. */
        PRESSIODE,
        /** Shree Maruti Courier Services Pvt Ltd. */
        SHREE_MARUTI,
        /** Logistic Worldwide Express (LWE Honkong). */
        LOGISTICSWORLDWIDE_HK,
        /** eFEx (E-Commerce Fulfillment & Express). */
        EFEX,
        /** Lotte Global Logistics. */
        LOTTE,
        /** Lone Star Overnight. */
        LONESTAR,
        /** Aprisa Express. */
        APRISAEXPRESS,
        /** BEL North Russia. */
        BEL_RS,
        /** OSM Worldwide. */
        OSM_WORLDWIDE,
        /** Westgate Global. */
        WESTGATE_GL,
        /** Fasttrack. */
        FASTRACK,
        /** DTD Express. */
        DTD_EXPR,
        /** AlfaTrex. */
        ALFATREX,
        /** ProMed Delivery. */
        PROMEDDELIVERY,
        /** Thabit Logistics. */
        THABIT_LOGISTICS,
        /** HCT LOGISTICS CO.LTD.. */
        HCT_LOGISTICS,
        /** Carry-Flap Co.. */
        CARRY_FLAP,
        /** Old Dominion Freight Line. */
        US_OLD_DOMINION,
        /** ANICAM BOX EXPRESS. */
        ANICAM_BOX,
        /** WanbExpress. */
        WANBEXPRESS,
        /** An Post. */
        AN_POST,
        /** DPD Local. */
        DPD_LOCAL,
        /** Stallion Express. */
        STALLIONEXPRESS,
        /** RaidereX. */
        RAIDEREX,
        /** ShopfansRU LLC. */
        SHOPFANS,
        /** Kyungdong Parcel. */
        KYUNGDONG_PARCEL,
        /** Champion Logistics. */
        CHAMPION_LOGISTICS,
        /** PICK UPP (Singapore). */
        PICKUPP_SGP,
        /** Morning Express. */
        MORNING_EXPRESS,
        /** NACEX. */
        NACEX,
        /** SortHub courier. */
        THENILE_WEBHOOK,
        /** Holisol. */
        HOLISOL,
        /** LBC EXPRESS INC.. */
        LBCEXPRESS_FTP,
        /** KURASI. */
        KURASI,
        /** USF Reddaway. */
        USF_REDDAWAY,
        /** APG eCommerce Solutions. */
        APG,
        /** BoxC courier. */
        CN_BOXC,
        /** ECOSCOOTING. */
        ECOSCOOTING,
        /** Mainway. */
        MAINWAY,
        /** Paperfly Private Limited. */
        PAPERFLY,
        /** Hound Express. */
        HOUNDEXPRESS,
        /** Boxberry courier. */
        BOX_BERRY,
        /** EP-Box courier. */
        EP_BOX,
        /** Plus UK Logistics. */
        PLUS_LOG_UK,
        /** Fulfilla. */
        FULFILLA,
        /** ASE KARGO. */
        ASE,
        /** MailPlus. */
        MAIL_PLUS,
        /** XPO logistics. */
        XPO_LOGISTICS,
        /** wnDirect. */
        WNDIRECT,
        /** Cloudwish Asia. */
        CLOUDWISH_ASIA,
        /** Zeleris. */
        ZELERIS,
        /** Gio Express. */
        GIO_EXPRESS,
        /** OCS WORLDWIDE. */
        OCS_WORLDWIDE,
        /** ARK Logistics. */
        ARK_LOGISTICS,
        /** Aquiline. */
        AQUILINE,
        /** Pilot Freight Services. */
        PILOT_FREIGHT,
        /** Qwintry Logistics. */
        QWINTRY,
        /** Danske Fragtaend. */
        DANSKE_FRAGT,
        /** Carriers courier. */
        CARRIERS,
        /** Rivo (Air canada). */
        AIR_CANADA_GLOBAL,
        /** PRESIDENT TRANSNET CORP. */
        PRESIDENT_TRANS,
        /** STEP FORWARD FREIGHT SERVICE CO LTD. */
        STEPFORWARDFS,
        /** Skynet UK. */
        SKYNET_UK,
        /** PITT OHIO. */
        PITTOHIO,
        /** Correos Express. */
        CORREOS_EXPRESS,
        /** RL Carriers. */
        RL_US,
        /** Destiny Transportation. */
        DESTINY,
        /** Yodel (www.yodel.co.uk). */
        UK_YODEL,
        /** CometTech. */
        COMET_TECH,
        /** DHL Parcel Russia. */
        DHL_PARCEL_RU,
        /** TNT Reference. */
        TNT_REFR,
        /** Shree Anjani Courier. */
        SHREE_ANJANI_COURIER,
        /** Mikropakket Belgium. */
        MIKROPAKKET_BE,
        /** RETS express. */
        ETS_EXPRESS,
        /** Colis Privé. */
        COLIS_PRIVE,
        /** Yunda Express. */
        CN_YUNDA,
        /** AAA Cooper. */
        AAA_COOPER,
        /** Rocket Parcel International. */
        ROCKET_PARCEL,
        /** 360 Lion Express. */
        _360_LION,
        /** PANDU. */
        PANDU,
        /** PROFESSIONAL COURIERS. */
        PROFESSIONAL_COURIERS,
        /** FLYTEXPRESS. */
        FLYTEXPRESS,
        /** LOGISTICSWORLDWIDE MY. */
        LOGISTICSWORLDWIDE_MY,
        /** CORREOS DE ESPANA. */
        CORREOS_DE_ESPANA,
        /** IMX. */
        IMX,
        /** FOUR PX EXPRESS. */
        FOUR_PX_EXPRESS,
        /** XPRESSBEES. */
        XPRESSBEES,
        /** pickupp_vnm. */
        PICKUPP_VNM,
        /** startrack_express. */
        STARTRACK_EXPRESS,
        /** fr_colissimo. */
        FR_COLISSIMO,
        /** nacex_spain_reference. */
        NACEX_SPAIN_REFERENCE,
        /** dhl_supply_chain_au. */
        DHL_SUPPLY_CHAIN_AU,
        /** Eshipping. */
        ESHIPPING,
        /** SHREE TIRUPATI COURIER SERVICES PVT. LTD.. */
        SHREETIRUPATI,
        /** HX Express. */
        HX_EXPRESS,
        /** INDOPAKET. */
        INDOPAKET,
        /** 17 Post Service. */
        CN_17_POST,
        /** K1 Express. */
        K1_EXPRESS,
        /** CJ GLS. */
        CJ_GLS,
        /** GDEX courier. */
        MYS_GDEX,
        /** Nationex courier. */
        NATIONEX,
        /** Anjun couriers. */
        ANJUN,
        /** FarGood. */
        FARGOOD,
        /** SMG Direct. */
        SMG_EXPRESS,
        /** RZY Express. */
        RZYEXPRESS,
        /** Southeastern Freight Lines. */
        SEFL,
        /** TNT-Click Italy. */
        TNT_CLICK_IT,
        /** Haidaibao. */
        HDB,
        /** Hipshipper. */
        HIPSHIPPER,
        /** RPX Logistics. */
        RPXLOGISTICS,
        /** Kuehne + Nagel. */
        KUEHNE,
        /** Nexive (TNT Post Italy). */
        IT_NEXIVE,
        /** PTS courier. */
        PTS,
        /** Swiss Post FTP. */
        SWISS_POST_FTP,
        /** Fastrak Services. */
        FASTRK_SERV,
        /** 4-72 Entregando. */
        _4_72,
        /** YRC courier. */
        US_YRC,
        /** PostNL International 3S. */
        POSTNL_INTL_3_S,
        /** Yilian (Elian) Supply Chain. */
        ELIAN_POST,
        /** Cubyn. */
        CUBYN,
        /** Saudi Post. */
        SAU_SAUDI_POST,
        /** ABX Express. */
        ABXEXPRESS_MY,
        /** HUAHANG EXPRESS. */
        HUAHAN_EXPRESS,
        /** Eshun international Logistic. */
        ZES_EXPRESS,
        /** ZeptoExpress. */
        ZEPTO_EXPRESS,
        /** Skynet World Wide Express South Africa. */
        SKYNET_ZA,
        /** Zeek2Door. */
        ZEEK_2_DOOR,
        /** Blink. */
        BLINKLASTMILE,
        /** UkrPoshta. */
        POSTA_UKR,
        /** C.H. Robinson Worldwide. */
        CHROBINSON,
        /** Post56. */
        CN_POST56,
        /** Courant Plus. */
        COURANT_PLUS,
        /** Scudex Express. */
        SCUDEX_EXPRESS,
        /** ShipEntegra. */
        SHIPENTEGRA,
        /** B2C courier Europe. */
        B_TWO_C_EUROPE,
        /** Cope Sensitive Freight. */
        COPE,
        /** Gati-KWE. */
        IND_GATI,
        /** WishPost. */
        CN_WISHPOST,
        /** NACEX Spain. */
        NACEX_ES,
        /** TAQBIN Hong Kong. */
        TAQBIN_HK,
        /** GlobalTranz. */
        GLOBALTRANZ,
        /** Qingdao HKD International Logistics. */
        HKD,
        /** BJS Distribution courier. */
        BJSHOMEDELIVERY,
        /** Omniva. */
        OMNIVA,
        /** Sutton Transport. */
        SUTTON,
        /** Panther Reference. */
        PANTHER_REFERENCE,
        /** SFC Service. */
        SFCSERVICE,
        /** LTL COURIER. */
        LTL,
        /** Park N Parcel. */
        PARKNPARCEL,
        /** Spring GDS. */
        SPRING_GDS,
        /** ECexpress. */
        ECEXPRESS,
        /** Interparcel Australia. */
        INTERPARCEL_AU,
        /** Agility. */
        AGILITY,
        /** XL Express. */
        XL_EXPRESS,
        /** Ader couriers. */
        ADERONLINE,
        /** Direct Couriers. */
        DIRECTCOURIERS,
        /** Planzer Group. */
        PLANZER,
        /** Sending Transporte Urgente y Comunicacion. */
        SENDING,
        /** Ninjavan Webhook. */
        NINJAVAN_WB,
        /** Nationwide Express Courier Services Bhd (www.nationwide.com.my). */
        NATIONWIDE_MY,
        /** Sendit. */
        SENDIT,
        /** Arrow XL. */
        GB_ARROW,
        /** GoJavas. */
        IND_GOJAVAS,
        /** Korea Post. */
        KPOST,
        /** DHL Freight. */
        DHL_FREIGHT,
        /** Bluecare Express Ltd. */
        BLUECARE,
        /** jindouyun courier. */
        JINDOUYUN,
        /** Trackon Couriers Pvt. Ltd. */
        TRACKON,
        /** Tuffnells Parcels Express. */
        GB_TUFFNELLS,
        /** TRUMPCARD LLC. */
        TRUMPCARD,
        /** eTotal Solution Limited. */
        ETOTAL,
        /** Zeek courier. */
        SFPLUS_WEBHOOK,
        /** SEKO Logistics. */
        SEKOLOGISTICS,
        /** Hermes Einrichtungs Service GmbH & Co. KG. */
        HERMES_2_MANN_HANDLING,
        /** DPD Local reference. */
        DPD_LOCAL_REF,
        /** United Delivery Service. */
        UDS,
        /** Specialised Freight. */
        ZA_SPECIALISED_FREIGHT,
        /** Kerry Express Thailand. */
        THA_KERRY,
        /** SEUR International. */
        PRT_INT_SEUR,
        /** Correios Brazil. */
        BRA_CORREIOS,
        /** New Zealand Post. */
        NZ_NZ_POST,
        /** Equick China. */
        CN_EQUICK,
        /** Malaysia Post EMS / Pos Laju. */
        MYS_EMS,
        /** Norsk Global. */
        GB_NORSK,
        /** MRW spain. */
        ESP_MRW,
        /** Packlink. */
        ESP_PACKLINK,
        /** Kangaroo Worldwide Express. */
        KANGAROO_MY,
        /** RPX Online. */
        RPX,
        /** XDP Express Reference. */
        XDP_UK_REFERENCE,
        /** ninja van (www.ninjavan.co). */
        NINJAVAN_MY,
        /** Adicional Logistics. */
        ADICIONAL,
        /** Red Carpet Logistics. */
        ROADBULL,
        /** Yakit courier. */
        YAKIT,
        /** MailAmericas. */
        MAILAMERICAS,
        /** Mikropakket. */
        MIKROPAKKET,
        /** Dynamic Logistics. */
        DYNALOGIC,
        /** DHL Spain(www.dhl.com). */
        DHL_ES,
        /** DHL Parcel NL. */
        DHL_PARCEL_NL,
        /** DHL Global Mail Asia (www.dhl.com). */
        DHL_GLOBAL_MAIL_ASIA,
        /** Dawn Wing. */
        DAWN_WING,
        /** Geniki Taxydromiki. */
        GENIKI_GR,
        /** hermesworld_uk. */
        HERMESWORLD_UK,
        /** Alphafast (www.alphafast.com). */
        ALPHAFAST,
        /** buylogic. */
        BUYLOGIC,
        /** Ekart logistics (ekartlogistics.com). */
        EKART,
        /** mexico senda express. */
        MEX_SENDA,
        /** SFC. */
        SFC_LOGISTICS,
        /** Posta Serbia. */
        POST_SERBIA,
        /** Delhivery India. */
        IND_DELHIVERY,
        /** DPD Germany. */
        DE_DPD_DELISTRACK,
        /** RPD2man Deliveries. */
        RPD2_MAN,
        /** SF Express (www.sf-express.com). */
        CN_SF_EXPRESS,
        /** Yanwen Logistics. */
        YANWEN,
        /** Skynet Malaysia. */
        MYS_SKYNET,
        /** correos mexico. */
        CORREOS_DE_MEXICO,
        /** CBL Logistica. */
        CBL_LOGISTICA,
        /** Estafeta (www.estafeta.com). */
        MEX_ESTAFETA,
        /** Austrian Post (Registered). */
        AU_AUSTRIAN_POST,
        /** Rincos. */
        RINCOS,
        /** DHL Netherland. */
        NLD_DHL,
        /** Russian post. */
        RUSSIAN_POST,
        /** CouriersPlease (couriersplease.com.au). */
        COURIERS_PLEASE,
        /** PostNord Logistics. */
        POSTNORD_LOGISTICS,
        /** Fedex. */
        FEDEX,
        /** DPE Express. */
        DPE_EXPRESS,
        /** DPD. */
        DPD,
        /** ADSone. */
        ADSONE,
        /** JNE Express (Jalur Nugraha Ekakurir). */
        IDN_JNE,
        /** The Courier Guy. */
        THECOURIERGUY,
        /** CNE Express. */
        CNEXPS,
        /** Chronopost Portugal. */
        PRT_CHRONOPOST,
        /** Landmark Global. */
        LANDMARK_GLOBAL,
        /** DHL International. */
        IT_DHL_ECOMMERCE,
        /** NACEX Spain. */
        ESP_NACEX,
        /** CTT Portugal. */
        PRT_CTT,
        /** Kiala. */
        BE_KIALA,
        /** Asendia UK. */
        ASENDIA_UK,
        /** TNT global. */
        GLOBAL_TNT,
        /** Iceland Post. */
        POSTUR_IS,
        /** eParcel Korea. */
        EPARCEL_KR,
        /** InPost Paczkomaty. */
        INPOST_PACZKOMATY,
        /** Poste italiane (www.poste.it). */
        IT_POSTE_ITALIA,
        /** Bpost (www.bpost.be). */
        BE_BPOST,
        /** Poczta Polska (www.poczta-polska.pl). */
        PL_POCZTA_POLSKA,
        /** Malaysia Post. */
        MYS_MYS_POST,
        /** Singapore Post. */
        SG_SG_POST,
        /** Thailand Post (www.thailandpost.co.th). */
        THA_THAILAND_POST,
        /** LexShip. */
        LEXSHIP,
        /** Fastway New Zealand. */
        FASTWAY_NZ,
        /** DHL Supply Chain Australia. */
        DHL_AU,
        /** Cosmetics Now. */
        COSTMETICSNOW,
        /** PFL. */
        PFLOGISTICS,
        /** Loomis Express. */
        LOOMIS_EXPRESS,
        /** GLS Italy. */
        GLS_ITALY,
        /** Line Clear Express & Logistics Sdn Bhd. */
        LINE,
        /** Gel Express Logistik. */
        GEL_EXPRESS,
        /** Huodull. */
        HUODULL,
        /** Ninja van Singapore. */
        NINJAVAN_SG,
        /** Janio Asia. */
        JANIO,
        /** AO Logistics. */
        AO_COURIER,
        /** BRT Bartolini(Sender Reference). */
        BRT_IT_SENDER_REF,
        /** SAILPOST. */
        SAILPOST,
        /** Lalamove. */
        LALAMOVE,
        /** NEW ZEALAND COURIERS. */
        NEWZEALAND_COURIERS,
        /** Etomars. */
        ETOMARS,
        /** VIR Transport. */
        VIRTRANSPORT,
        /** Wizmo. */
        WIZMO,
        /** Palletways. */
        PALLETWAYS,
        /** i-dika. */
        I_DIKA,
        /** CFL Logistics. */
        CFL_LOGISTICS,
        /** GEM Worldwide. */
        GEMWORLDWIDE,
        /** Tai Wan Global Business. */
        GLOBAL_EXPRESS,
        /** Transgroup courier. */
        LOGISTYX_TRANSGROUP,
        /** West Bank Courier. */
        WESTBANK_COURIER,
        /** Arco Spedizioni SP. */
        ARCO_SPEDIZIONI,
        /** YDH express. */
        YDH_EXPRESS,
        /** Parcelink Logistics. */
        PARCELINKLOGISTICS,
        /** CND Express. */
        CNDEXPRESS,
        /** NOX NightTimeExpress. */
        NOX_NIGHT_TIME_EXPRESS,
        /** Aeronet couriers. */
        AERONET,
        /** LTIAN EXP. */
        LTIANEXP,
        /** Integra2. */
        INTEGRA2_FTP,
        /** PARCEL ONE. */
        PARCELONE,
        /** Innight Express Germany GmbH (nox NachtExpress). */
        NOX_NACHTEXPRESS,
        /** China Post. */
        CN_CHINA_POST_EMS,
        /** Chukou1. */
        CHUKOU1,
        /** GLS General Logistics Systems Slovakia s.r.o.. */
        GLS_SLOV,
        /** OrangeDS (Orange Distribution Solutions Inc). */
        ORANGE_DS,
        /** Joom Logistics. */
        JOOM_LOGIS,
        /** StarTrack (startrack.com.au). */
        AUS_STARTRACK,
        /** dhl Global. */
        DHL,
        /** APC postal logistics germany. */
        GB_APC,
        /** Bonds Courier Service (bondscouriers.com.au). */
        BONDSCOURIERS,
        /** Japan Post. */
        JPN_JAPAN_POST,
        /** United States Postal Service. */
        USPS,
        /** WinIt. */
        WINIT,
        /** OCA Argentina. */
        ARG_OCA,
        /** Taiwan Post. */
        TW_TAIWAN_POST,
        /** DMM Network. */
        DMM_NETWORK,
        /** TNT Express. */
        TNT,
        /** BH Posta (www.posta.ba). */
        BH_POSTA,
        /** Postnord sweden. */
        SWE_POSTNORD,
        /** Canada Post. */
        CA_CANADA_POST,
        /** Wiseloads. */
        WISELOADS,
        /** Asendia HonKong. */
        ASENDIA_HK,
        /** GLS Netherland. */
        NLD_GLS,
        /** Redpack. */
        MEX_REDPACK,
        /** Jet-Ship Worldwide. */
        JET_SHIP,
        /** DHL Express. */
        DE_DHL_EXPRESS,
        /** Ninja van Thai. */
        NINJAVAN_THAI,
        /** Raben Group. */
        RABEN_GROUP,
        /** ASM(GLS Spain). */
        ESP_ASM,
        /** Hrvatska posta. */
        HRV_HRVATSKA,
        /** Estes Express Lines. */
        GLOBAL_ESTES,
        /** Lietuvos pastas. */
        LTU_LIETUVOS,
        /** DHL Benelux. */
        BEL_DHL,
        /** Australia Post. */
        AU_AU_POST,
        /** SPEEDEX couriers. */
        SPEEDEXCOURIER,
        /** Colissimo. */
        FR_COLIS,
        /** Aramex. */
        ARAMEX,
        /** DPEX (www.dpex.com). */
        DPEX,
        /** Airpak Express. */
        MYS_AIRPAK,
        /** Cuckoo Express. */
        CUCKOOEXPRESS,
        /** DPD Poland. */
        DPD_POLAND,
        /** PostNL International. */
        NLD_POSTNL,
        /** Nim Express. */
        NIM_EXPRESS,
        /** Quantium. */
        QUANTIUM,
        /** Sendle. */
        SENDLE,
        /** Redur Spain. */
        ESP_REDUR,
        /** Matkahuolto. */
        MATKAHUOLTO,
        /** Cpacket couriers. */
        CPACKET,
        /** Posti courier. */
        POSTI,
        /** Hunter Express. */
        HUNTER_EXPRESS,
        /** Choir Express Indonesia. */
        CHOIR_EXP,
        /** Legion Express. */
        LEGION_EXPRESS,
        /** austrian post. */
        AUSTRIAN_POST_EXPRESS,
        /** Grupo ampm. */
        GRUPO,
        /** Post Roman (www.posta-romana.ro). */
        POSTA_RO,
        /** Interparcel UK. */
        INTERPARCEL_UK,
        /** ABF Freight. */
        GLOBAL_ABF,
        /** Posten Norge (www.posten.no). */
        POSTEN_NORGE,
        /** Xpert Delivery. */
        XPERT_DELIVERY,
        /** DHl (Reference number). */
        DHL_REFR,
        /** DHL HonKong. */
        DHL_HK,
        /** SKYNET UAE. */
        SKYNET_UAE,
        /** Gojek. */
        GOJEK,
        /** Yodel International. */
        YODEL_INTNL,
        /** Janco Ecommerce. */
        JANCO,
        /** YTO Express. */
        YTO,
        /** Wise Express. */
        WISE_EXPRESS,
        /** J&T Express Vietnam. */
        JTEXPRESS_VN,
        /** FedEx International MailService. */
        FEDEX_INTL_MLSERV,
        /** VAMOX. */
        VAMOX,
        /** AMS Group. */
        AMS_GRP,
        /** DHL Japan. */
        DHL_JP,
        /** HR Parcel. */
        HRPARCEL,
        /** GESWL Express. */
        GESWL,
        /** Blue Star. */
        BLUESTAR,
        /** CDEK TR. */
        CDEK_TR,
        /** Innovel courier. */
        DESCARTES,
        /** Deltec Courier. */
        DELTEC_UK,
        /** DTDC express. */
        DTDC_EXPRESS,
        /** tourline. */
        TOURLINE,
        /** B&H Worldwide. */
        BH_WORLDWIDE,
        /** OCS ANA Group. */
        OCS,
        /** yingnuo logistics. */
        YINGNUO_LOGISTICS,
        /** United Parcel Service. */
        UPS,
        /** Toll IPEC. */
        TOLL,
        /** SEUR portugal. */
        PRT_SEUR,
        /** DTDC Australia. */
        DTDC_AU,
        /** Dynamic Logistics. */
        THA_DYNAMIC_LOGISTICS,
        /** UBI Smart Parcel. */
        UBI_LOGISTICS,
        /** FedEx Cross Border. */
        FEDEX_CROSSBORDER,
        /** A1Post. */
        A1_POST,
        /** Tazmanian Freight Systems. */
        TAZMANIAN_FREIGHT,
        /** CJ International malaysia. */
        CJ_INT_MY,
        /** Saia LTL Freight. */
        SAIA_FREIGHT,
        /** Qxpress. */
        SG_QXPRESS,
        /** Nhans Solutions. */
        NHANS_SOLUTIONS,
        /** DPD France. */
        DPD_FR,
        /** Coordinadora. */
        COORDINADORA,
        /** Grupo logistico Andreani. */
        ANDREANI,
        /** Doora Logistics. */
        DOORA,
        /** Interparcel New Zealand. */
        INTERPARCEL_NZ,
        /** Jam Express Philippines. */
        PHL_JAMEXPRESS,
        /** bel_belgium_post. */
        BEL_BELGIUM_POST,
        /** us_apc. */
        US_APC,
        /** idn_pos. */
        IDN_POS,
        /** fr_mondial. */
        FR_MONDIAL,
        /** DE DHL. */
        DE_DHL,
        /** hk_rpx. */
        HK_RPX,
        /** dhl_pieceid. */
        DHL_PIECEID,
        /** vnpost_ems. */
        VNPOST_EMS,
        /** rrdonnelley. */
        RRDONNELLEY,
        /** dpd_de. */
        DPD_DE,
        /** delcart_in. */
        DELCART_IN,
        /** imexglobalsolutions. */
        IMEXGLOBALSOLUTIONS,
        /** ACOMMERCE. */
        ACOMMERCE,
        /** eurodis. */
        EURODIS,
        /** CANPAR. */
        CANPAR,
        /** GLS. */
        GLS,
        /** Ecom Express. */
        IND_ECOM,
        /** Envialia. */
        ESP_ENVIALIA,
        /** dhl UK. */
        DHL_UK,
        /** SMSA Express. */
        SMSA_EXPRESS,
        /** TNT France. */
        TNT_FR,
        /** DEX-I courier. */
        DEX_I,
        /** Budbee courier. */
        BUDBEE_WEBHOOK,
        /** Copa Airlines Courier. */
        COPA_COURIER,
        /** Vietnam Post. */
        VNM_VIETNAM_POST,
        /** DPD HongKong. */
        DPD_HK,
        /** Toll New Zealand. */
        TOLL_NZ,
        /** Echo courier. */
        ECHO,
        /** FedEx® Freight. */
        FEDEX_FR,
        /** Border Express. */
        BORDEREXPRESS,
        /** MailPlus (Japan). */
        MAILPLUS_JPN,
        /** TNT UK Reference. */
        TNT_UK_REFR,
        /** KEC courier. */
        KEC,
        /** DPD Romania. */
        DPD_RO,
        /** TNT_JP. */
        TNT_JP,
        /** TH_CJ. */
        TH_CJ,
        /** EC_CN. */
        EC_CN,
        /** FASTWAY_UK. */
        FASTWAY_UK,
        /** FASTWAY_US. */
        FASTWAY_US,
        /** GLS_DE. */
        GLS_DE,
        /** GLS_ES. */
        GLS_ES,
        /** GLS_FR. */
        GLS_FR,
        /** MONDIAL_BE. */
        MONDIAL_BE,
        /** SGT_IT. */
        SGT_IT,
        /** TNT_CN. */
        TNT_CN,
        /** TNT_DE. */
        TNT_DE,
        /** TNT_ES. */
        TNT_ES,
        /** TNT_PL. */
        TNT_PL,
        /** PARCELFORCE. */
        PARCELFORCE,
        /** SWISS POST. */
        SWISS_POST,
        /** TOLL IPEC. */
        TOLL_IPEC,
        /** AIR 21. */
        AIR_21,
        /** AIRSPEED. */
        AIRSPEED,
        /** BERT. */
        BERT,
        /** BLUEDART. */
        BLUEDART,
        /** COLLECTPLUS. */
        COLLECTPLUS,
        /** COURIERPLUS. */
        COURIERPLUS,
        /** COURIER POST. */
        COURIER_POST,
        /** dhl_global_mail. */
        DHL_GLOBAL_MAIL,
        /** dpd_uk. */
        DPD_UK,
        /** DELTEC DE. */
        DELTEC_DE,
        /** deutsche_de. */
        DEUTSCHE_DE,
        /** DOTZOT. */
        DOTZOT,
        /** elta_gr. */
        ELTA_GR,
        /** ems_cn. */
        EMS_CN,
        /** ECARGO. */
        ECARGO,
        /** ENSENDA. */
        ENSENDA,
        /** fercam_it. */
        FERCAM_IT,
        /** fastway_za. */
        FASTWAY_ZA,
        /** fastway_au. */
        FASTWAY_AU,
        /** first_logisitcs. */
        FIRST_LOGISITCS,
        /** GEODIS. */
        GEODIS,
        /** GLOBEGISTICS. */
        GLOBEGISTICS,
        /** GREYHOUND. */
        GREYHOUND,
        /** jetship_my. */
        JETSHIP_MY,
        /** LION PARCEL. */
        LION_PARCEL,
        /** AEROFLASH. */
        AEROFLASH,
        /** ONTRAC. */
        ONTRAC,
        /** SAGAWA. */
        SAGAWA,
        /** SIODEMKA. */
        SIODEMKA,
        /** startrack. */
        STARTRACK,
        /** tnt_au. */
        TNT_AU,
        /** tnt_it. */
        TNT_IT,
        /** TRANSMISSION. */
        TRANSMISSION,
        /** YAMATO. */
        YAMATO,
        /** dhl_it. */
        DHL_IT,
        /** dhl_at. */
        DHL_AT,
        /** LOGISTICSWORLDWIDE KR. */
        LOGISTICSWORLDWIDE_KR,
        /** gls_spain. */
        GLS_SPAIN,
        /** amazon_uk_api. */
        AMAZON_UK_API,
        /** dpd_fr_reference. */
        DPD_FR_REFERENCE,
        /** dhlparcel_uk. */
        DHLPARCEL_UK,
        /** megasave. */
        MEGASAVE,
        /** qualitypost. */
        QUALITYPOST,
        /** ids_logistics. */
        IDS_LOGISTICS,
        /** joyingbox. */
        JOYINGBOX,
        /** panther_order_number. */
        PANTHER_ORDER_NUMBER,
        /** watkins_shepard. */
        WATKINS_SHEPARD,
        /** fasttrack. */
        FASTTRACK,
        /** up_express. */
        UP_EXPRESS,
        /** elogistica. */
        ELOGISTICA,
        /** ecourier. */
        ECOURIER,
        /** cj_philippines. */
        CJ_PHILIPPINES,
        /** speedex. */
        SPEEDEX,
        /** orangeconnex. */
        ORANGECONNEX,
        /** tecor. */
        TECOR,
        /** saee. */
        SAEE,
        /** gls_italy_ftp. */
        GLS_ITALY_FTP,
        /** delivere. */
        DELIVERE,
        /** yycom. */
        YYCOM,
        /** Adicional Logistics. */
        ADICIONAL_PT,
        /** DKSH. */
        DKSH,
        /** Nippon Express. */
        NIPPON_EXPRESS_FTP,
        /** GO Logistics & Storage. */
        GOLS,
        /** FUJIE EXPRESS. */
        FUJEXP,
        /** QTrack. */
        QTRACK,
        /** OM LOGISTICS LTD. */
        OMLOGISTICS_API,
        /** GDPharm Logistics. */
        GDPHARM,
        /** MISUMI Group Inc.. */
        MISUMI_CN,
        /** Rivo. */
        AIR_CANADA,
        /** City Express. */
        CITY56_WEBHOOK,
        /** Sagawa. */
        SAGAWA_API,
        /** KedaEX. */
        KEDAEX,
        /** Pgeon. */
        PGEON_API,
        /** We World Express. */
        WEWORLDEXPRESS,
        /** J&T International logistics. */
        JT_LOGISTICS,
        /** Trusk France. */
        TRUSK,
        /** ViaXpress. */
        VIAXPRESS,
        /** DHL Supply Chain Indonesia. */
        DHL_SUPPLYCHAIN_ID,
        /** Zuellig Pharma Korea. */
        ZUELLIGPHARMA_SFTP,
        /** Meest. */
        MEEST,
        /** Toll Priority. */
        TOLL_PRIORITY,
        /** Mothership. */
        MOTHERSHIP_API,
        /** Capital Transport. */
        CAPITAL,
        /** Europacket+. */
        EUROPAKET_API,
        /** HFD. */
        HFD,
        /** Tourline Express. */
        TOURLINE_REFERENCE,
        /** GIO Express Inc. */
        GIO_ECOURIER,
        /** CN Logistics. */
        CN_LOGISTICS,
        /** Pandion. */
        PANDION,
        /** Bpost API. */
        BPOST_API,
        /** Passport Shipping. */
        PASSPORTSHIPPING,
        /** Pakajo World. */
        PAKAJO,
        /** DACHSER. */
        DACHSER,
        /** Yusen Logistics. */
        YUSEN_SFTP,
        /** Shypmax. */
        SHYPLITE,
        /** Xingyunyi Logistics. */
        XYY,
        /** Metropolitan Warehouse & Delivery. */
        MWD,
        /** Faxe Cargo. */
        FAXECARGO,
        /** Groupe Mazet. */
        MAZET,
        /** First Logistics. */
        FIRST_LOGISTICS_API,
        /** SPRINT PACK. */
        SPRINT_PACK,
        /** Hermes Germany. */
        HERMES_DE_FTP,
        /** Concise. */
        CONCISE,
        /** Kerry Express TaiWan. */
        KERRY_EXPRESS_TW_API,
        /** EWE Global Express. */
        EWE,
        /** Fast Despatch Logistics Limited. */
        FASTDESPATCH,
        /** AB Custom Group. */
        ABCUSTOM_SFTP,
        /** Chazki. */
        CHAZKI,
        /** Shippie. */
        SHIPPIE,
        /** GEODIS - Distribution & Express. */
        GEODIS_API,
        /** Naqel Express. */
        NAQEL_EXPRESS,
        /** Papa. */
        PAPA_WEBHOOK,
        /** Forward Air. */
        FORWARDAIR,
        /** Dialogo Logistica. */
        DIALOGO_LOGISTICA_API,
        /** Lalamove. */
        LALAMOVE_API,
        /** Tomydoor. */
        TOMYDOOR,
        /** Kronos Express. */
        KRONOS_WEBHOOK,
        /** J&T CARGO. */
        JTCARGO,
        /** T-cat. */
        T_CAT,
        /** Concise. */
        CONCISE_WEBHOOK,
        /** Teleport. */
        TELEPORT_WEBHOOK,
        /** The Custom Companies. */
        CUSTOMCO_API,
        /** Shopee Xpress. */
        SPX_TH,
        /** Bollore Logistics. */
        BOLLORE_LOGISTICS,
        /** ClickLink. */
        CLICKLINK_SFTP,
        /** M3 Logistics. */
        M3_LOGISTICS,
        /** Vietnam Post. */
        VNPOST_API,
        /** Axlehire. */
        AXLEHIRE_FTP,
        /** Shadowfax. */
        SHADOWFAX,
        /** EVRi. */
        MYHERMES_UK_API,
        /** Daiichi Freight System Inc. */
        DAIICHI,
        /** Mensajeros Urbanos. */
        MENSAJEROSURBANOS_API,
        /** PolarSpeed Inc. */
        POLARSPEED,
        /** iDexpress Indonesia. */
        IDEXPRESS_ID,
        /** Payo. */
        PAYO,
        /** Whistl. */
        WHISTL_SFTP,
        /** INTEX Paketdienst GmbH. */
        INTEX_DE,
        /** Trans2u. */
        TRANS2_U,
        /** Product Care Services Limited. */
        PRODUCTCAREGROUP_SFTP,
        /** Big Smart. */
        BIGSMART,
        /** Expeditors API Reference. */
        EXPEDITORS_API_REF,
        /** AIT. */
        AITWORLDWIDE_API,
        /** World Courier. */
        WORLDCOURIER,
        /** Quiqup. */
        QUIQUP,
        /** Agediss. */
        AGEDISS_SFTP,
        /** Andreani. */
        ANDREANI_API,
        /** CRL Express. */
        CRLEXPRESS,
        /** SMARTCAT. */
        SMARTCAT,
        /** Crossflight Limited. */
        CROSSFLIGHT,
        /** Pro Carrier. */
        PROCARRIER,
        /** DHL (Reference number). */
        DHL_REFERENCE_API,
        /** Seino. */
        SEINO_API,
        /** WSP Express. */
        WSPEXPRESS,
        /** Kronos Express. */
        KRONOS,
        /** Total Express. */
        TOTAL_EXPRESS_API,
        /** PARCLL. */
        PARCLL,
        /** Xpedigo. */
        XPEDIGO,
        /** StarTrack. */
        STAR_TRACK_WEBHOOK,
        /** Georgian Post. */
        GPOST,
        /** UCS. */
        UCS,
        /** DMF. */
        DMFGROUP,
        /** Coordinadora. */
        COORDINADORA_API,
        /** Marken. */
        MARKEN,
        /** NTL logistics. */
        NTL,
        /** Red je Pakketje. */
        REDJEPAKKETJE,
        /** Allied Express (FTP). */
        ALLIED_EXPRESS_FTP,
        /** Mondial Relay Spain(Punto Pack). */
        MONDIALRELAY_ES,
        /** Naeko Logistics. */
        NAEKO_FTP,
        /** Mhi. */
        MHI,
        /** Shippify, Inc. */
        SHIPPIFY,
        /** Malca Amit. */
        MALCA_AMIT_API,
        /** J&T Express Singapore. */
        JTEXPRESS_SG_API,
        /** DACHSER. */
        DACHSER_WEB,
        /** Flight Logistics Group. */
        FLIGHTLG,
        /** Cago. */
        CAGO,
        /** ComOne Express. */
        COM1_EXPRESS,
        /** Tonami. */
        TONAMI_FTP,
        /** PACKFLEET. */
        PACKFLEET,
        /** Purolator International. */
        PUROLATOR_INTERNATIONAL,
        /** Wineshipping. */
        WINESHIPPING_WEBHOOK,
        /** DHL Spain Domestic. */
        DHL_ES_SFTP,
        /** 網家速配股份有限公司. */
        PCHOME_API,
        /** Czech Post. */
        CESKAPOSTA_API,
        /** Go Rush. */
        GORUSH,
        /** HomeRunner. */
        HOMERUNNER,
        /** Amazon order. */
        AMAZON_ORDER,
        /** Estes Forwarding Worldwide. */
        EFWNOW_API,
        /** CBL Logistica (API). */
        CBL_LOGISTICA_API,
        /** NimbusPost. */
        NIMBUSPOST,
        /** Logwin Logistics. */
        LOGWIN_LOGISTICS,
        /** Sequoialog. */
        NOWLOG_API,
        /** DPD Netherlands. */
        DPD_NL,
        /** Dependable Supply Chain Services. */
        GODEPENDABLE,
        /** Top Ideal Express. */
        ESDEX,
        /** Kiitäjät. */
        LOGISYSTEMS_SFTP,
        /** Expeditors. */
        EXPEDITORS,
        /** Snt Global Etrax. */
        SNTGLOBAL_API,
        /** ShipX. */
        SHIPX,
        /** Quickstat Courier LLC. */
        QINTL_API,
        /** Packs. */
        PACKS,
        /** PostNL International. */
        POSTNL_INTERNATIONAL,
        /** Amazon. */
        AMAZON_EMAIL_PUSH,
        /** DHL. */
        DHL_API,
        /** Shopee Express. */
        SPX,
        /** AxleHire. */
        AXLEHIRE,
        /** ICS COURIER. */
        ICSCOURIER,
        /** Dialogo Logistica. */
        DIALOGO_LOGISTICA,
        /** ShunBang Express. */
        SHUNBANG_EXPRESS,
        /** TCS. */
        TCS_API,
        /** SF Express China. */
        SF_EXPRESS_CN,
        /** Packeta. */
        PACKETA,
        /** Teliway SIC Express. */
        SIC_TELIWAY,
        /** Mondial Relay France. */
        MONDIALRELAY_FR,
        /** InTime. */
        INTIME_FTP,
        /** 京东物流. */
        JD_EXPRESS,
        /** Fastbox. */
        FASTBOX,
        /** Patheon Logistics. */
        PATHEON,
        /** India Post Domestic. */
        INDIA_POST,
        /** Tipsa Reference. */
        TIPSA_REF,
        /** Eco Freight. */
        ECOFREIGHT,
        /** VOX SOLUCION EMPRESARIAL SRL. */
        VOX,
        /** Direct Freight Express. */
        DIRECTFREIGHT_AU_REF,
        /** Best Transport. */
        BESTTRANSPORT_SFTP,
        /** Australia Post. */
        AUSTRALIA_POST_API,
        /** FragilePAK. */
        FRAGILEPAK_SFTP,
        /** FlipXpress. */
        FLIPXP,
        /** Value Logistics. */
        VALUE_WEBHOOK,
        /** Daeshin. */
        DAESHIN,
        /** Sherpa. */
        SHERPA,
        /** Metropolitan Warehouse & Delivery. */
        MWD_API,
        /** SmartKargo. */
        SMARTKARGO,
        /** DNJ Express. */
        DNJ_EXPRESS,
        /** Go People. */
        GOPEOPLE,
        /** mySendle. */
        MYSENDLE_API,
        /** Aramex. */
        ARAMEX_API,
        /** Pidge. */
        PIDGE,
        /** TP Logistic. */
        THAIPARCELS,
        /** Panther Reference. */
        PANTHER_REFERENCE_API,
        /** Posta Plus. */
        POSTAPLUS,
        /** BUFFALO. */
        BUFFALO,
        /** U-ENVIOS. */
        U_ENVIOS,
        /** Elite Express. */
        ELITE_CO,
        /** Roche Internal Courier. */
        ROCHE_INTERNAL_SFTP,
        /** DB Schenker Iceland. */
        DBSCHENKER_ICELAND,
        /** TNT France Reference. */
        TNT_FR_REFERENCE,
        /** Newgistics API. */
        NEWGISTICSAPI,
        /** Glovo. */
        GLOVO,
        /** G.I.G. */
        GWLOGIS_API,
        /** Spreetail. */
        SPREETAIL_API,
        /** Moova. */
        MOOVA,
        /** Plycon Transportation Group. */
        PLYCONGROUP,
        /** USPS Informed Visibility - Webhook. */
        USPS_WEBHOOK,
        /** maergo. */
        REIMAGINEDELIVERY,
        /** Eurodifarm. */
        EDF_FTP,
        /** DAO365. */
        DAO365,
        /** BioCair. */
        BIOCAIR_FTP,
        /** Ransa. */
        RANSA_WEBHOOK,
        /** SHIPXPRESS. */
        SHIPXPRES,
        /** Courant Plus. */
        COURANT_PLUS_API,
        /** SHIPA. */
        SHIPA,
        /** Home Logistics. */
        HOMELOGISTICS,
        /** DX. */
        DX,
        /** Poste Italiane Paccocelere. */
        POSTE_ITALIANE_PACCOCELERE,
        /** Toll Group. */
        TOLL_WEBHOOK,
        /** LCT do Brasil. */
        LCTBR_API,
        /** DX Freight. */
        DX_FREIGHT,
        /** DHL Express. */
        DHL_SFTP,
        /** Shiprocket X. */
        SHIPROCKET,
        /** Uber. */
        UBER_WEBHOOK,
        /** Stat Overnight. */
        STATOVERNIGHT,
        /** Burd Delivery. */
        BURD,
        /** Fastship Express. */
        FASTSHIP,
        /** IB Venture. */
        IBVENTURE_WEBHOOK,
        /** Gati-KWE. */
        GATI_KWE_API,
        /** CryoPDP. */
        CRYOPDP_FTP,
        /** HUBBED. */
        HUBBED,
        /** Tipsa API. */
        TIPSA_API,
        /** Aras Cargo. */
        ARASKARGO,
        /** Thijs Logistiek. */
        THIJS_NL,
        /** ATS Healthcare. */
        ATSHEALTHCARE_REFERENCE,
        /** 99minutos. */
        _99_MINUTOS,
        /** Hellenic (Greece) Post. */
        HELLENIC_POST,
        /** HSM Global. */
        HSM_GLOBAL,
        /** MNX. */
        MNX,
        /** N&M Transfer Co., Inc.. */
        NMTRANSFER,
        /** Logysto. */
        LOGYSTO,
        /** India Post International. */
        INDIA_POST_INT,
        /** Swiship IN. */
        AMAZON_FBA_SWISHIP_IN,
        /** SRT Transport. */
        SRT_TRANSPORT,
        /** Bomi Group. */
        BOMI,
        /** Deliverr. */
        DELIVERR_SFTP,
        /** HSDEXPRESS. */
        HSDEXPRESS,
        /** SimpleTire. */
        SIMPLETIRE_WEBHOOK,
        /** Hunter Express. */
        HUNTER_EXPRESS_SFTP,
        /** UPS. */
        UPS_API,
        /** WOO YOUNG LOGISTICS CO.,LTD.. */
        WOOYOUNG_LOGISTICS_SFTP,
        /** PHSE. */
        PHSE_API,
        /** Wish. */
        WISH_EMAIL_PUSH,
        /** Northline. */
        NORTHLINE,
        /** Med Africa Logistics. */
        MEDAFRICA,
        /** DPD Austria. */
        DPD_AT_SFTP,
        /** Anteraja. */
        ANTERAJA,
        /** DHL Global Forwarding API. */
        DHL_GLOBAL_FORWARDING_API,
        /** LBC EXPRESS INC.. */
        LBCEXPRESS_API,
        /** Sims Global. */
        SIMSGLOBAL,
        /** CDL Last Mile. */
        CDLDELIVERS,
        /** TYP. */
        TYP,
        /** Testing Courier. */
        TESTING_COURIER_WEBHOOK,
        /** Pandago. */
        PANDAGO_API,
        /** Royal Mail. */
        ROYAL_MAIL_FTP,
        /** Thunder Express Australia. */
        THUNDEREXPRESS,
        /** Secretlab. */
        SECRETLAB_WEBHOOK,
        /** Setel Express. */
        SETEL,
        /** JD Worldwide. */
        JD_WORLDWIDE,
        /** DPD Russia. */
        DPD_RU_API,
        /** Argents Express Group. */
        ARGENTS_WEBHOOK,
        /** Post ONE. */
        POSTONE,
        /** Tusk Logistics. */
        TUSKLOGISTICS,
        /** Rhenus Logistics UK. */
        RHENUS_UK_API,
        /** Yamato Singapore. */
        TAQBIN_SG_API,
        /** Inntralog GmbH. */
        INNTRALOG_SFTP,
        /** Day & Ross. */
        DAYROSS,
        /** Correos Express (API). */
        CORREOSEXPRESS_API,
        /** International Seur API. */
        INTERNATIONAL_SEUR_API,
        /** Yodel API. */
        YODEL_API,
        /** Hero Express. */
        HEROEXPRESS,
        /** DHL supply chain India. */
        DHL_SUPPLYCHAIN_IN,
        /** Urgent Cargus. */
        URGENT_CARGUS,
        /** FRONTdoor Collective. */
        FRONTDOORCORP,
        /** J&T Express Philippines. */
        JTEXPRESS_PH,
        /** Parcelstars. */
        PARCELSTARS_WEBHOOK,
        /** DPD Slovakia. */
        DPD_SK_SFTP,
        /** Movianto. */
        MOVIANTO,
        /** Ozeparts Shipping. */
        OZEPARTS_SHIPPING,
        /** KargomKolay (CargoMini). */
        KARGOMKOLAY,
        /** Trunkrs. */
        TRUNKRS,
        /** Omni Returns. */
        OMNIRPS_WEBHOOK,
        /** Chile Express. */
        CHILEXPRESS,
        /** Testing Courier. */
        TESTING_COURIER,
        /** JNE (API). */
        JNE_API,
        /** BJS Distribution, Storage & Couriers - FTP. */
        BJSHOMEDELIVERY_FTP,
        /** D Express. */
        DEXPRESS_WEBHOOK,
        /** USPS API. */
        USPS_API,
        /** TransVirtual. */
        TRANSVIRTUAL,
        /** solistica. */
        SOLISTICA_API,
        /** Chienventure. */
        CHIENVENTURE_WEBHOOK,
        /** DPD UK. */
        DPD_UK_SFTP,
        /** InPost. */
        INPOST_UK,
        /** Javit. */
        JAVIT,
        /** ZTO Express China. */
        ZTO_DOMESTIC,
        /** DHL Global Forwarding Guatemala. */
        DHL_GT_API,
        /** CEVA Package. */
        CEVA_TRACKING,
        /** Komon Express. */
        KOMON_EXPRESS,
        /** East West Courier Pte Ltd. */
        EASTWESTCOURIER_FTP,
        /** Danniao. */
        DANNIAO,
        /** Spectran. */
        SPECTRAN,
        /** Deliver-iT. */
        DELIVER_IT,
        /** Relais Colis. */
        RELAISCOLIS,
        /** GLS Spain. */
        GLS_SPAIN_API,
        /** PostPlus. */
        POSTPLUS,
        /** Airterra. */
        AIRTERRA,
        /** GIO Express Ecourier. */
        GIO_ECOURIER_API,
        /** DPD Switzerland. */
        DPD_CH_SFTP,
        /** FedEx®. */
        FEDEX_API,
        /** INTERSMARTTRANS & SOLUTIONS SL. */
        INTERSMARTTRANS,
        /** Hermes UK. */
        HERMES_UK_SFTP,
        /** Exelot Ltd.. */
        EXELOT_FTP,
        /** DHL GLOBAL FORWARDING PANAMÁ. */
        DHL_PA_API,
        /** Vir Transport. */
        VIRTRANSPORT_SFTP,
        /** Worldnet Logistics. */
        WORLDNET,
        /** Instabox. */
        INSTABOX_WEBHOOK,
        /** Keuhne + Nagel Global. */
        KNG,
        /** Flash Express. */
        FLASHEXPRESS_WEBHOOK,
        /** Magyar Posta. */
        MAGYAR_POSTA_API,
        /** WeShip. */
        WESHIP_API,
        /** Ohi. */
        OHI_WEBHOOK,
        /** MUDITA. */
        MUDITA,
        /** Bluedart. */
        BLUEDART_API,
        /** T-cat. */
        T_CAT_API,
        /** ADS Express. */
        ADS,
        /** HR Parcel. */
        HERMES_IT,
        /** FitzMark. */
        FITZMARK_API,
        /** Posti API. */
        POSTI_API,
        /** SMSA Express. */
        SMSA_EXPRESS_WEBHOOK,
        /** Tamer Logistics. */
        TAMERGROUP_WEBHOOK,
        /** Livrapide. */
        LIVRAPIDE,
        /** Nippon Express. */
        NIPPON_EXPRESS,
        /** Better Trucks. */
        BETTERTRUCKS,
        /** FAN COURIER EXPRESS. */
        FAN,
        /** USPS Flats (Pitney Bowes). */
        PB_USPSFLATS_FTP,
        /** Parcel Right. */
        PARCELRIGHT,
        /** iThink Logistics. */
        ITHINKLOGISTICS,
        /** Kerry Logistics. */
        KERRY_EXPRESS_TH_WEBHOOK,
        /** eCoutier. */
        ECOUTIER,
        /** SENHONG INTERNATIONAL LOGISTICS. */
        SHOWL,
        /** BRT Bartolini API. */
        BRT_IT_API,
        /** Rixon Logistics. */
        RIXONHK_API,
        /** DB Schenker. */
        DBSCHENKER_API,
        /** Ilyang logistics. */
        ILYANGLOGIS,
        /** Mail Boxes Etc.. */
        MAIL_BOX_ETC,
        /** WeShip. */
        WESHIP,
        /** DHL eCommerce Solutions. */
        DHL_GLOBAL_MAIL_API,
        /** Activos24. */
        ACTIVOS24_API,
        /** ATS Healthcare. */
        ATSHEALTHCARE,
        /** Luwjistik. */
        LUWJISTIK,
        /** Gebrüder Weiss. */
        GW_WORLD,
        /** fairsenden. */
        FAIRSENDEN_API,
        /** SerVIP. */
        SERVIP_WEBHOOK,
        /** Swiship. */
        SWISHIP,
        /** Transport Ambientales. */
        TANET,
        /** SHENZHEN HOTSIN CARGO INT'L FORWARDING CO.,LTD. */
        HOTSIN_CARGO,
        /** Direx. */
        DIREX,
        /** HuanTong. */
        HUANTONG,
        /** iMile. */
        IMILE_API,
        /** Au Express. */
        AUEXPRESS,
        /** NYT SUPPLY CHAIN LOGISTICS Co.,LTD. */
        NYTLOGISTICS,
        /** DSV Futurewave. */
        DSV_REFERENCE,
        /** Novofarma. */
        NOVOFARMA_WEBHOOK,
        /** AIT. */
        AITWORLDWIDE_SFTP,
        /** Olive. */
        SHOPOLIVE,
        /** Fast & Furious. */
        FNF_ZA,
        /** DHL eCommerce Greater China. */
        DHL_ECOMMERCE_GC,
        /** Fetchr. */
        FETCHR,
        /** Starlinks Global. */
        STARLINKS_API,
        /** YYEXPRESS. */
        YYEXPRESS,
        /** Servientrega. */
        SERVIENTREGA,
        /** HanJin. */
        HANJIN,
        /** Spanish Seur. */
        SPANISH_SEUR_FTP,
        /** DX (B2B). */
        DX_B2_B_CONNUM,
        /** Helthjem. */
        HELTHJEM_API,
        /** Inexpost. */
        INEXPOST,
        /** A2B Express Logistics. */
        A2_B_BA,
        /** Rhenus Logistics. */
        RHENUS_GROUP,
        /** Sber Logistics. */
        SBERLOGISTICS_RU,
        /** Malca-Amit. */
        MALCA_AMIT,
        /** Professional Parcel Logistics. */
        PPL,
        /** OSM Worldwide. */
        OSM_WORLDWIDE_SFTP,
        /** ACI Logistix. */
        ACILOGISTIX,
        /** Optima Courier. */
        OPTIMACOURIER,
        /** Nova Poshta API. */
        NOVA_POSHTA_API,
        /** Loggi. */
        LOGGI,
        /** YiFan Express. */
        YIFAN,
        /** My DynaLogic. */
        MYDYNALOGIC,
        /** Morning Global. */
        MORNINGLOBAL,
        /** Concise. */
        CONCISE_API,
        /** Falcon Express. */
        FXTRAN,
        /** Deliver Your Parcel. */
        DELIVERYOURPARCEL_ZA,
        /** uParcel. */
        UPARCEL,
        /** Mobi Logistica. */
        MOBI_BR,
        /** T&W Delivery. */
        LOGINEXT_WEBHOOK,
        /** EMS. */
        EMS,
        /** Speedy. */
        SPEEDY,
        /** Zoom. */
        ZOOM_RED,
        /** Navlungo. */
        NAVLUNGO,
        /** Castle Parcels. */
        CASTLEPARCELS,
        /** Weee. */
        WEEE,
        /** Packaly. */
        PACKALY,
        /** Yunhuipost. */
        YUNHUIPOST,
        /** YouParcel. */
        YOUPARCEL,
        /** Leman. */
        LEMAN,
        /** Moovin. */
        MOOVIN,
        /** Urb-it. */
        URB_IT,
        /** Multientrega. */
        MULTIENTREGAPANAMA,
        /** Jusdasr. */
        JUSDASR,
        /** Discount Post. */
        DISCOUNTPOST,
        /** Rhenus Logistics UK. */
        RHENUS_UK,
        /** Swiship JP. */
        SWISHIP_JP,
        /** GLS USA. */
        GLS_US,
        /** Southwestern Motor Transport. Inc. */
        SMTL,
        /** Discount Post Emega. */
        EMEGA,
        /** EXPRESSONE Slovenia. */
        EXPRESSONE_SV,
        /** hepsiJET. */
        HEPSIJET,
        /** Welivery. */
        WELIVERY,
        /** Bringer Parcel Services. */
        BRINGER,
        /** EasyRoutes. */
        EASYROUTES,
        /** MRW. */
        MRW,
        /** RPM. */
        RPM,
        /** DPD Portugal. */
        DPD_PRT,
        /** GLS Romania. */
        GLS_ROMANIA,
        /** LM Parcel. */
        LMPARCEL,
        /** GTA GSM. */
        GTAGSM,
        /** DOMINO. */
        DOMINO,
        /** eShipper. */
        ESHIPPER,
        /** Transpak Inc.. */
        TRANSPAK,
        /** Xindus. */
        XINDUS,
        /** Aoyue. */
        AOYUE,
        /** Easyparcel. */
        EASYPARCEL,
        /** EXPRESSONE. */
        EXPRESSONE,
        /** Sendeo Kargo. */
        SENDEO_KARGO,
        /** Speedaf Express. */
        SPEEDAF,
        /** eTower. */
        ETOWER,
        /** GC Express. */
        GCX,
        /** Ninjavan Vietnam. */
        NINJAVAN_VN,
        /** Allegro. */
        ALLEGRO,
        /** Jumppoint. */
        JUMPPOINT,
        /** ShipGlobal. */
        SHIPGLOBAL_US,
        /** Kinisi Transport Pty Ltd. */
        KINISI,
        /** Oakh Harbour Freight Lines. */
        OAKH,
        /** American West. */
        AWEST,
        /** Barsan Global Lojistik. */
        BARSAN,
        /** Energo Logistic. */
        ENERGOLOGISTIC,
        /** Madrooex. */
        MADROOEX,
        /** GoBolt. */
        GOBOLT,
        /** Swiss Universal Express. */
        SWISS_UNIVERSAL_EXPRESS,
        /** IOR Direct Solutions. */
        IORDIRECT,
        /** xmszm. */
        XMSZM,
        /** GLS Hungary. */
        GLS_HUN,
        /** Sendy Express. */
        SENDY,
        /** Brauns Express. */
        BRAUNSEXPRESS,
        /** Grand Slam Express. */
        GRANDSLAMEXPRESS,
        /** XGS. */
        XGS,
        /** OTS. */
        OTSCHILE,
        /** Pack-Up. */
        PACK_UP,
        /** Parcelstars. */
        PARCELSTARS,
        /** Team Express Service LLC. */
        TEAMEXPRESSLLC,
        /** Asyad Express. */
        ASYADEXPRESS,
        /** TDN. */
        TDN,
        /** Early Bird. */
        EARLYBIRD,
        /** Cacesa. */
        CACESA,
        /** Parceljet. */
        PARCELJET,
        /** MNG Kargo. */
        MNG_KARGO,
        /** Super Pac Line. */
        SUPERPACKLINE,
        /** SpeedX. */
        SPEEDX,
        /** Vesyl. */
        VESYL,
        /** Sky King. */
        SKYKING,
        /** DIR. */
        DIRMENSAJERIA,
        /** Netlogix. */
        NETLOGIXGROUP,
        /** ZYEX. */
        ZYOU,
        /** Jawar. */
        JAWAR,
        /** Associate Global Systems. */
        AGSYSTEMS,
        /** GPS. */
        GPS,
        /** PTT Kargo. */
        PTT_KARGO,
        /** Maergo. */
        MAERGO,
        /** AICS. */
        ARIHANTCOURIER,
        /** VicTas Freight Express. */
        VTFE,
        /** Yunant. */
        YUNANT,
        /** Urbify. */
        URBIFY,
        /** pack-man. */
        PACK_MAN,
        /** LIEFERGRUN. */
        LIEFERGRUN,
        /** Obibox. */
        OBIBOX,
        /** Paikeda. */
        PAIKEDA,
        /** Scotty. */
        SCOTTY,
        /** Intelcom. */
        INTELCOM_CA,
        /** swe. */
        SWE,
        /** Asendia Global. */
        ASENDIA,
        /** DPD Austria. */
        DPD_AT,
        /** Relay. */
        RELAY,
        /** ATA. */
        ATA,
        /** SkyExpress Internationals. */
        SKYEXPRESS_INTERNATIONAL,
        /** Surat Kargo. */
        SURAT_KARGO,
        /** SG LINK. */
        SGLINK,
        /** FleetOptics. */
        FLEETOPTICSINC,
        /** shopline. */
        SHOPLINE,
        /** PIGGYSHIP. */
        PIGGYSHIP,
        /** LogoiX. */
        LOGOIX,
        /** Kolay Gelsin. */
        KOLAY_GELSIN,
        /** Associated Couriers. */
        ASSOCIATED_COURIERS,
        /** ups-checker. */
        UPS_CHECKER,
        /** Wineshipping. */
        WINESHIPPING,
        /** Spedisci online. */
        SPEDISCI,
        /** Fourkites. */
        FOURKITES,
        /** Etonas. */
        ETONAS,
        /** Fin Mile. */
        FINMILE,
        /** Uniuni. */
        UNIUNI,
        /** Rodonaves. */
        RODONAVES,
        /** Inpost Italy. */
        INPOST_IT,
        /** Tforce Freight. */
        TFORCE_FREIGHT,
        /** Rich Mom. */
        RICHMOM,
        /** Corriere Franco. */
        FRANCO,
        /** Ecparcel. */
        ECPARCEL,
        /** Fedex China. */
        FEDEX_CHINA,
        /** Gofo Express. */
        GOFO_EXPRESS,
        /** Shipbob. */
        SHIPBOB,
        /** Jersey Post Group. */
        JERSEYPOST_ATLAS,
        /** Coretrails. */
        CORETRAILS,
        /** Rhenus Logistics Italy. */
        RHENUS_ITALY,
        /** Jadlog. */
        JADLOG,
        /** Jitsu. */
        JITSU,
        /** Yanwen Express. */
        YANWEN_EXPRESS,
        /** Dashlink. */
        DASHLINK,
        /** Seino Super Express. */
        SEINO_SUPER_EXPRESS,
        /** Floship. */
        FLOSHIP,
        /** Metro Supply Chain. */
        METROSCG,
        /** Sendparcel. */
        SENDPARCEL,
        /** P2p. */
        P2_P,
        /** Cn Express. */
        CN_EXPRESS,
        /** Cirro Track. */
        CIRROTRACK,
        /** Land Logistics. */
        LAND_LOGISTICS,
        /** Veho. */
        VEHO,
        /** Medline. */
        MEDLINE,
        /** Vdtrack. */
        VDTRACK,
        /** Sino Scm. */
        SINO_SCM,
        /** 3pe Express. */
        _3_PE_EXPRESS,
        /** Swiftx. */
        SWIFTX,
        /** Sfyd Express. */
        SFYDEXPRESS,
        /** Toptrans. */
        TOPTRANS,
        _UNKNOWN,
    }

    fun known(): Known = knownValue

    @JvmSynthetic
    override fun toJsonElement(): JsonElement =
        SdkJson.instance.encodeToJsonElement(Serializer, this)

    internal object Serializer :
        StringEnumSerializer<ShipmentCarrier>(
            KNOWN,
            { raw -> ShipmentCarrier(raw, Known._UNKNOWN) },
        )

    companion object {
        /** DPD Russia. */
        @JvmField val DPD_RU: ShipmentCarrier = ShipmentCarrier("DPD_RU", Known.DPD_RU)

        /** Bulgarian Posts. */
        @JvmField
        val BG_BULGARIAN_POST: ShipmentCarrier =
            ShipmentCarrier("BG_BULGARIAN_POST", Known.BG_BULGARIAN_POST)

        /** Koreapost (www.koreapost.go.kr). */
        @JvmField
        val KR_KOREA_POST: ShipmentCarrier = ShipmentCarrier("KR_KOREA_POST", Known.KR_KOREA_POST)

        /** Courier IT. */
        @JvmField
        val ZA_COURIERIT: ShipmentCarrier = ShipmentCarrier("ZA_COURIERIT", Known.ZA_COURIERIT)

        /** DPD France (formerly exapaq). */
        @JvmField val FR_EXAPAQ: ShipmentCarrier = ShipmentCarrier("FR_EXAPAQ", Known.FR_EXAPAQ)

        /** Emirates Post. */
        @JvmField
        val ARE_EMIRATES_POST: ShipmentCarrier =
            ShipmentCarrier("ARE_EMIRATES_POST", Known.ARE_EMIRATES_POST)

        /** GAC. */
        @JvmField val GAC: ShipmentCarrier = ShipmentCarrier("GAC", Known.GAC)

        /** Geis CZ. */
        @JvmField val GEIS: ShipmentCarrier = ShipmentCarrier("GEIS", Known.GEIS)

        /** SF Express. */
        @JvmField val SF_EX: ShipmentCarrier = ShipmentCarrier("SF_EX", Known.SF_EX)

        /** Pago Logistics. */
        @JvmField val PAGO: ShipmentCarrier = ShipmentCarrier("PAGO", Known.PAGO)

        /** MyHermes UK. */
        @JvmField val MYHERMES: ShipmentCarrier = ShipmentCarrier("MYHERMES", Known.MYHERMES)

        /** Diamond Eurogistics Limited. */
        @JvmField
        val DIAMOND_EUROGISTICS: ShipmentCarrier =
            ShipmentCarrier("DIAMOND_EUROGISTICS", Known.DIAMOND_EUROGISTICS)

        /** Corporate Couriers. */
        @JvmField
        val CORPORATECOURIERS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("CORPORATECOURIERS_WEBHOOK", Known.CORPORATECOURIERS_WEBHOOK)

        /** Bond courier. */
        @JvmField val BOND: ShipmentCarrier = ShipmentCarrier("BOND", Known.BOND)

        /** Omni Parcel. */
        @JvmField val OMNIPARCEL: ShipmentCarrier = ShipmentCarrier("OMNIPARCEL", Known.OMNIPARCEL)

        /** Slovenska pošta. */
        @JvmField val SK_POSTA: ShipmentCarrier = ShipmentCarrier("SK_POSTA", Known.SK_POSTA)

        /** purolator. */
        @JvmField val PUROLATOR: ShipmentCarrier = ShipmentCarrier("PUROLATOR", Known.PUROLATOR)

        /** Mena 360 (Fetchr). */
        @JvmField
        val FETCHR_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("FETCHR_WEBHOOK", Known.FETCHR_WEBHOOK)

        /** TDG – The Delivery Group. */
        @JvmField
        val THEDELIVERYGROUP: ShipmentCarrier =
            ShipmentCarrier("THEDELIVERYGROUP", Known.THEDELIVERYGROUP)

        /** Cello Square. */
        @JvmField
        val CELLO_SQUARE: ShipmentCarrier = ShipmentCarrier("CELLO_SQUARE", Known.CELLO_SQUARE)

        /** TONDA GLOBAL. */
        @JvmField val TARRIVE: ShipmentCarrier = ShipmentCarrier("TARRIVE", Known.TARRIVE)

        /** MDS Collivery Pty (Ltd). */
        @JvmField val COLLIVERY: ShipmentCarrier = ShipmentCarrier("COLLIVERY", Known.COLLIVERY)

        /** Mainfreight. */
        @JvmField
        val MAINFREIGHT: ShipmentCarrier = ShipmentCarrier("MAINFREIGHT", Known.MAINFREIGHT)

        /** First Flight Couriers. */
        @JvmField
        val IND_FIRSTFLIGHT: ShipmentCarrier =
            ShipmentCarrier("IND_FIRSTFLIGHT", Known.IND_FIRSTFLIGHT)

        /** ACS Worldwide Express. */
        @JvmField
        val ACSWORLDWIDE: ShipmentCarrier = ShipmentCarrier("ACSWORLDWIDE", Known.ACSWORLDWIDE)

        /** Amstan Logistics. */
        @JvmField val AMSTAN: ShipmentCarrier = ShipmentCarrier("AMSTAN", Known.AMSTAN)

        /** OkayParcel. */
        @JvmField val OKAYPARCEL: ShipmentCarrier = ShipmentCarrier("OKAYPARCEL", Known.OKAYPARCEL)

        /** Envialia Reference. */
        @JvmField
        val ENVIALIA_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("ENVIALIA_REFERENCE", Known.ENVIALIA_REFERENCE)

        /** Seur Spain. */
        @JvmField val SEUR_ES: ShipmentCarrier = ShipmentCarrier("SEUR_ES", Known.SEUR_ES)

        /** Continental. */
        @JvmField
        val CONTINENTAL: ShipmentCarrier = ShipmentCarrier("CONTINENTAL", Known.CONTINENTAL)

        /** FDSEXPRESS. */
        @JvmField val FDSEXPRESS: ShipmentCarrier = ShipmentCarrier("FDSEXPRESS", Known.FDSEXPRESS)

        /** Swiship UK. */
        @JvmField
        val AMAZON_FBA_SWISHIP: ShipmentCarrier =
            ShipmentCarrier("AMAZON_FBA_SWISHIP", Known.AMAZON_FBA_SWISHIP)

        /** Wyngs. */
        @JvmField val WYNGS: ShipmentCarrier = ShipmentCarrier("WYNGS", Known.WYNGS)

        /** DHL Active Tracing. */
        @JvmField
        val DHL_ACTIVE_TRACING: ShipmentCarrier =
            ShipmentCarrier("DHL_ACTIVE_TRACING", Known.DHL_ACTIVE_TRACING)

        /** Zyllem. */
        @JvmField val ZYLLEM: ShipmentCarrier = ShipmentCarrier("ZYLLEM", Known.ZYLLEM)

        /** Ruston. */
        @JvmField val RUSTON: ShipmentCarrier = ShipmentCarrier("RUSTON", Known.RUSTON)

        /** Xpost.ph. */
        @JvmField val XPOST: ShipmentCarrier = ShipmentCarrier("XPOST", Known.XPOST)

        /** correos Express (www.correos.es). */
        @JvmField val CORREOS_ES: ShipmentCarrier = ShipmentCarrier("CORREOS_ES", Known.CORREOS_ES)

        /** DHL France (www.dhl.com). */
        @JvmField val DHL_FR: ShipmentCarrier = ShipmentCarrier("DHL_FR", Known.DHL_FR)

        /** Pan-Asia International. */
        @JvmField val PAN_ASIA: ShipmentCarrier = ShipmentCarrier("PAN_ASIA", Known.PAN_ASIA)

        /** BRT couriers Italy (www.brt.it). */
        @JvmField val BRT_IT: ShipmentCarrier = ShipmentCarrier("BRT_IT", Known.BRT_IT)

        /** SRE Korea (www.srekorea.co.kr). */
        @JvmField val SRE_KOREA: ShipmentCarrier = ShipmentCarrier("SRE_KOREA", Known.SRE_KOREA)

        /** Spee-Dee Delivery. */
        @JvmField val SPEEDEE: ShipmentCarrier = ShipmentCarrier("SPEEDEE", Known.SPEEDEE)

        /** TNT UK Limited (www.tnt.com). */
        @JvmField val TNT_UK: ShipmentCarrier = ShipmentCarrier("TNT_UK", Known.TNT_UK)

        /** Venipak. */
        @JvmField val VENIPAK: ShipmentCarrier = ShipmentCarrier("VENIPAK", Known.VENIPAK)

        /** SHREE NANDAN COURIER. */
        @JvmField
        val SHREENANDANCOURIER: ShipmentCarrier =
            ShipmentCarrier("SHREENANDANCOURIER", Known.SHREENANDANCOURIER)

        /** Croshot. */
        @JvmField val CROSHOT: ShipmentCarrier = ShipmentCarrier("CROSHOT", Known.CROSHOT)

        /** NIpost (www.nipost.gov.ng). */
        @JvmField val NIPOST_NG: ShipmentCarrier = ShipmentCarrier("NIPOST_NG", Known.NIPOST_NG)

        /** ePost Global. */
        @JvmField val EPST_GLBL: ShipmentCarrier = ShipmentCarrier("EPST_GLBL", Known.EPST_GLBL)

        /** Newgistics. */
        @JvmField val NEWGISTICS: ShipmentCarrier = ShipmentCarrier("NEWGISTICS", Known.NEWGISTICS)

        /** Post of Slovenia. */
        @JvmField
        val POST_SLOVENIA: ShipmentCarrier = ShipmentCarrier("POST_SLOVENIA", Known.POST_SLOVENIA)

        /** Jersey Post. */
        @JvmField
        val JERSEY_POST: ShipmentCarrier = ShipmentCarrier("JERSEY_POST", Known.JERSEY_POST)

        /** Bombino Express Pvt. */
        @JvmField val BOMBINOEXP: ShipmentCarrier = ShipmentCarrier("BOMBINOEXP", Known.BOMBINOEXP)

        /** WMG Delivery. */
        @JvmField val WMG: ShipmentCarrier = ShipmentCarrier("WMG", Known.WMG)

        /** XQ Express. */
        @JvmField val XQ_EXPRESS: ShipmentCarrier = ShipmentCarrier("XQ_EXPRESS", Known.XQ_EXPRESS)

        /** Furdeco. */
        @JvmField val FURDECO: ShipmentCarrier = ShipmentCarrier("FURDECO", Known.FURDECO)

        /** LHT Express. */
        @JvmField
        val LHT_EXPRESS: ShipmentCarrier = ShipmentCarrier("LHT_EXPRESS", Known.LHT_EXPRESS)

        /** South African Post Office. */
        @JvmField
        val SOUTH_AFRICAN_POST_OFFICE: ShipmentCarrier =
            ShipmentCarrier("SOUTH_AFRICAN_POST_OFFICE", Known.SOUTH_AFRICAN_POST_OFFICE)

        /** SPOTON Logistics Pvt Ltd. */
        @JvmField val SPOTON: ShipmentCarrier = ShipmentCarrier("SPOTON", Known.SPOTON)

        /** Dimerco Express Group. */
        @JvmField val DIMERCO: ShipmentCarrier = ShipmentCarrier("DIMERCO", Known.DIMERCO)

        /** cyprus post. */
        @JvmField
        val CYPRUS_POST_CYP: ShipmentCarrier =
            ShipmentCarrier("CYPRUS_POST_CYP", Known.CYPRUS_POST_CYP)

        /** AB Custom Group. */
        @JvmField val ABCUSTOM: ShipmentCarrier = ShipmentCarrier("ABCUSTOM", Known.ABCUSTOM)

        /** deliverE. */
        @JvmField
        val IND_DELIVREE: ShipmentCarrier = ShipmentCarrier("IND_DELIVREE", Known.IND_DELIVREE)

        /** Best Express. */
        @JvmField
        val CN_BESTEXPRESS: ShipmentCarrier =
            ShipmentCarrier("CN_BESTEXPRESS", Known.CN_BESTEXPRESS)

        /** DX (SFTP). */
        @JvmField val DX_SFTP: ShipmentCarrier = ShipmentCarrier("DX_SFTP", Known.DX_SFTP)

        /** PICK UPP. */
        @JvmField
        val PICKUPP_MYS: ShipmentCarrier = ShipmentCarrier("PICKUPP_MYS", Known.PICKUPP_MYS)

        /** FMX. */
        @JvmField val FMX: ShipmentCarrier = ShipmentCarrier("FMX", Known.FMX)

        /** Hellmann Worldwide Logistics. */
        @JvmField val HELLMANN: ShipmentCarrier = ShipmentCarrier("HELLMANN", Known.HELLMANN)

        /** Ship It Asia. */
        @JvmField
        val SHIP_IT_ASIA: ShipmentCarrier = ShipmentCarrier("SHIP_IT_ASIA", Known.SHIP_IT_ASIA)

        /** Kerry eCommerce. */
        @JvmField
        val KERRY_ECOMMERCE: ShipmentCarrier =
            ShipmentCarrier("KERRY_ECOMMERCE", Known.KERRY_ECOMMERCE)

        /** Frete Rapido. */
        @JvmField
        val FRETERAPIDO: ShipmentCarrier = ShipmentCarrier("FRETERAPIDO", Known.FRETERAPIDO)

        /** Pitney Bowes. */
        @JvmField
        val PITNEY_BOWES: ShipmentCarrier = ShipmentCarrier("PITNEY_BOWES", Known.PITNEY_BOWES)

        /** Xpressen courier. */
        @JvmField
        val XPRESSEN_DK: ShipmentCarrier = ShipmentCarrier("XPRESSEN_DK", Known.XPRESSEN_DK)

        /** Spanish Seur API. */
        @JvmField
        val SEUR_SP_API: ShipmentCarrier = ShipmentCarrier("SEUR_SP_API", Known.SEUR_SP_API)

        /** DELIVERYONTIME LOGISTICS PVT LTD. */
        @JvmField
        val DELIVERYONTIME: ShipmentCarrier =
            ShipmentCarrier("DELIVERYONTIME", Known.DELIVERYONTIME)

        /** JINSUNG TRADING. */
        @JvmField val JINSUNG: ShipmentCarrier = ShipmentCarrier("JINSUNG", Known.JINSUNG)

        /** Trans Kargo Internasional. */
        @JvmField
        val TRANS_KARGO: ShipmentCarrier = ShipmentCarrier("TRANS_KARGO", Known.TRANS_KARGO)

        /** Swiship DE. */
        @JvmField val SWISHIP_DE: ShipmentCarrier = ShipmentCarrier("SWISHIP_DE", Known.SWISHIP_DE)

        /** Ivoy courier. */
        @JvmField
        val IVOY_WEBHOOK: ShipmentCarrier = ShipmentCarrier("IVOY_WEBHOOK", Known.IVOY_WEBHOOK)

        /** Airmee couriers. */
        @JvmField
        val AIRMEE_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("AIRMEE_WEBHOOK", Known.AIRMEE_WEBHOOK)

        /** dhl benelux. */
        @JvmField
        val DHL_BENELUX: ShipmentCarrier = ShipmentCarrier("DHL_BENELUX", Known.DHL_BENELUX)

        /** FirstMile. */
        @JvmField val FIRSTMILE: ShipmentCarrier = ShipmentCarrier("FIRSTMILE", Known.FIRSTMILE)

        /** Fastway Ireland. */
        @JvmField val FASTWAY_IR: ShipmentCarrier = ShipmentCarrier("FASTWAY_IR", Known.FASTWAY_IR)

        /** Hua Han Logistics. */
        @JvmField val HH_EXP: ShipmentCarrier = ShipmentCarrier("HH_EXP", Known.HH_EXP)

        /** Mypostonline. */
        @JvmField
        val MYS_MYPOST_ONLINE: ShipmentCarrier =
            ShipmentCarrier("MYS_MYPOST_ONLINE", Known.MYS_MYPOST_ONLINE)

        /** THT Netherland. */
        @JvmField val TNT_NL: ShipmentCarrier = ShipmentCarrier("TNT_NL", Known.TNT_NL)

        /** TIPSA courier. */
        @JvmField val TIPSA: ShipmentCarrier = ShipmentCarrier("TIPSA", Known.TIPSA)

        /** TAQBIN Malaysia. */
        @JvmField val TAQBIN_MY: ShipmentCarrier = ShipmentCarrier("TAQBIN_MY", Known.TAQBIN_MY)

        /** KGM Hub. */
        @JvmField val KGMHUB: ShipmentCarrier = ShipmentCarrier("KGMHUB", Known.KGMHUB)

        /** Internet Express. */
        @JvmField val INTEXPRESS: ShipmentCarrier = ShipmentCarrier("INTEXPRESS", Known.INTEXPRESS)

        /** Overseas Express. */
        @JvmField val OVERSE_EXP: ShipmentCarrier = ShipmentCarrier("OVERSE_EXP", Known.OVERSE_EXP)

        /** One click delivery services. */
        @JvmField val ONECLICK: ShipmentCarrier = ShipmentCarrier("ONECLICK", Known.ONECLICK)

        /** Roadbull Logistics. */
        @JvmField
        val ROADRUNNER_FREIGHT: ShipmentCarrier =
            ShipmentCarrier("ROADRUNNER_FREIGHT", Known.ROADRUNNER_FREIGHT)

        /** GLS Croatia. */
        @JvmField val GLS_CROTIA: ShipmentCarrier = ShipmentCarrier("GLS_CROTIA", Known.GLS_CROTIA)

        /** MRW courier. */
        @JvmField val MRW_FTP: ShipmentCarrier = ShipmentCarrier("MRW_FTP", Known.MRW_FTP)

        /** Blue Express. */
        @JvmField val BLUEX: ShipmentCarrier = ShipmentCarrier("BLUEX", Known.BLUEX)

        /** Daylight Transport. */
        @JvmField val DYLT: ShipmentCarrier = ShipmentCarrier("DYLT", Known.DYLT)

        /** DPD Ireland. */
        @JvmField val DPD_IR: ShipmentCarrier = ShipmentCarrier("DPD_IR", Known.DPD_IR)

        /** Sin Global Express. */
        @JvmField val SIN_GLBL: ShipmentCarrier = ShipmentCarrier("SIN_GLBL", Known.SIN_GLBL)

        /** Tuffnells Parcels Express- Reference. */
        @JvmField
        val TUFFNELLS_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("TUFFNELLS_REFERENCE", Known.TUFFNELLS_REFERENCE)

        /** CJ Packet. */
        @JvmField val CJPACKET: ShipmentCarrier = ShipmentCarrier("CJPACKET", Known.CJPACKET)

        /** Milkman courier. */
        @JvmField val MILKMAN: ShipmentCarrier = ShipmentCarrier("MILKMAN", Known.MILKMAN)

        /** ASIGNA courier. */
        @JvmField val ASIGNA: ShipmentCarrier = ShipmentCarrier("ASIGNA", Known.ASIGNA)

        /** One World Express. */
        @JvmField
        val ONEWORLDEXPRESS: ShipmentCarrier =
            ShipmentCarrier("ONEWORLDEXPRESS", Known.ONEWORLDEXPRESS)

        /** RoyalShipments. */
        @JvmField val ROYAL_MAIL: ShipmentCarrier = ShipmentCarrier("ROYAL_MAIL", Known.ROYAL_MAIL)

        /** Viaxpress. */
        @JvmField
        val VIA_EXPRESS: ShipmentCarrier = ShipmentCarrier("VIA_EXPRESS", Known.VIA_EXPRESS)

        /** TIG Freight. */
        @JvmField val TIGFREIGHT: ShipmentCarrier = ShipmentCarrier("TIGFREIGHT", Known.TIGFREIGHT)

        /** ZTO Express. */
        @JvmField
        val ZTO_EXPRESS: ShipmentCarrier = ShipmentCarrier("ZTO_EXPRESS", Known.ZTO_EXPRESS)

        /** 2GO Courier. */
        @JvmField val TWO_GO: ShipmentCarrier = ShipmentCarrier("TWO_GO", Known.TWO_GO)

        /** IML courier. */
        @JvmField val IML: ShipmentCarrier = ShipmentCarrier("IML", Known.IML)

        /** Intel-Valley Supply chain (ShenZhen) Co. Ltd. */
        @JvmField
        val INTEL_VALLEY: ShipmentCarrier = ShipmentCarrier("INTEL_VALLEY", Known.INTEL_VALLEY)

        /** EFS (E-commerce Fulfillment Service). */
        @JvmField val EFS: ShipmentCarrier = ShipmentCarrier("EFS", Known.EFS)

        /** UK mail (ukmail.com). */
        @JvmField val UK_UK_MAIL: ShipmentCarrier = ShipmentCarrier("UK_UK_MAIL", Known.UK_UK_MAIL)

        /** RAM courier. */
        @JvmField val RAM: ShipmentCarrier = ShipmentCarrier("RAM", Known.RAM)

        /** Allied Express. */
        @JvmField
        val ALLIEDEXPRESS: ShipmentCarrier = ShipmentCarrier("ALLIEDEXPRESS", Known.ALLIEDEXPRESS)

        /** APC overnight (apc-overnight.com). */
        @JvmField
        val APC_OVERNIGHT: ShipmentCarrier = ShipmentCarrier("APC_OVERNIGHT", Known.APC_OVERNIGHT)

        /** Shippit. */
        @JvmField val SHIPPIT: ShipmentCarrier = ShipmentCarrier("SHIPPIT", Known.SHIPPIT)

        /** TFM Xpress. */
        @JvmField val TFM: ShipmentCarrier = ShipmentCarrier("TFM", Known.TFM)

        /** M Xpress Sdn Bhd. */
        @JvmField val M_XPRESS: ShipmentCarrier = ShipmentCarrier("M_XPRESS", Known.M_XPRESS)

        /** Haidaibao (BOX). */
        @JvmField val HDB_BOX: ShipmentCarrier = ShipmentCarrier("HDB_BOX", Known.HDB_BOX)

        /** Clevy Links. */
        @JvmField
        val CLEVY_LINKS: ShipmentCarrier = ShipmentCarrier("CLEVY_LINKS", Known.CLEVY_LINKS)

        /** Beone Logistics. */
        @JvmField val IBEONE: ShipmentCarrier = ShipmentCarrier("IBEONE", Known.IBEONE)

        /** Fiege Netherlands. */
        @JvmField val FIEGE_NL: ShipmentCarrier = ShipmentCarrier("FIEGE_NL", Known.FIEGE_NL)

        /** KWE Global. */
        @JvmField val KWE_GLOBAL: ShipmentCarrier = ShipmentCarrier("KWE_GLOBAL", Known.KWE_GLOBAL)

        /** CTC Express. */
        @JvmField
        val CTC_EXPRESS: ShipmentCarrier = ShipmentCarrier("CTC_EXPRESS", Known.CTC_EXPRESS)

        /** Amazon Shipping. */
        @JvmField val AMAZON: ShipmentCarrier = ShipmentCarrier("AMAZON", Known.AMAZON)

        /** Morelink. */
        @JvmField val MORE_LINK: ShipmentCarrier = ShipmentCarrier("MORE_LINK", Known.MORE_LINK)

        /** JX courier. */
        @JvmField val JX: ShipmentCarrier = ShipmentCarrier("JX", Known.JX)

        /** Easy Mail. */
        @JvmField val EASY_MAIL: ShipmentCarrier = ShipmentCarrier("EASY_MAIL", Known.EASY_MAIL)

        /** A Duie Pyle. */
        @JvmField val ADUIEPYLE: ShipmentCarrier = ShipmentCarrier("ADUIEPYLE", Known.ADUIEPYLE)

        /** Panther. */
        @JvmField val GB_PANTHER: ShipmentCarrier = ShipmentCarrier("GB_PANTHER", Known.GB_PANTHER)

        /** Expresssale. */
        @JvmField
        val EXPRESSSALE: ShipmentCarrier = ShipmentCarrier("EXPRESSSALE", Known.EXPRESSSALE)

        /** Detrack. */
        @JvmField val SG_DETRACK: ShipmentCarrier = ShipmentCarrier("SG_DETRACK", Known.SG_DETRACK)

        /** Trunkrs courier. */
        @JvmField
        val TRUNKRS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("TRUNKRS_WEBHOOK", Known.TRUNKRS_WEBHOOK)

        /** Matdespatch. */
        @JvmField
        val MATDESPATCH: ShipmentCarrier = ShipmentCarrier("MATDESPATCH", Known.MATDESPATCH)

        /** GLS Logistic Systems Canada Ltd./Dicom. */
        @JvmField val DICOM: ShipmentCarrier = ShipmentCarrier("DICOM", Known.DICOM)

        /** MBW Courier Inc.. */
        @JvmField val MBW: ShipmentCarrier = ShipmentCarrier("MBW", Known.MBW)

        /** Cambodia Post. */
        @JvmField
        val KHM_CAMBODIA_POST: ShipmentCarrier =
            ShipmentCarrier("KHM_CAMBODIA_POST", Known.KHM_CAMBODIA_POST)

        /** Sinotrans. */
        @JvmField val SINOTRANS: ShipmentCarrier = ShipmentCarrier("SINOTRANS", Known.SINOTRANS)

        /** BRT Bartolini(Parcel ID). */
        @JvmField
        val BRT_IT_PARCELID: ShipmentCarrier =
            ShipmentCarrier("BRT_IT_PARCELID", Known.BRT_IT_PARCELID)

        /** DHL Supply Chain APAC. */
        @JvmField
        val DHL_SUPPLY_CHAIN: ShipmentCarrier =
            ShipmentCarrier("DHL_SUPPLY_CHAIN", Known.DHL_SUPPLY_CHAIN)

        /** DHL Poland. */
        @JvmField val DHL_PL: ShipmentCarrier = ShipmentCarrier("DHL_PL", Known.DHL_PL)

        /** TopYou. */
        @JvmField val TOPYOU: ShipmentCarrier = ShipmentCarrier("TOPYOU", Known.TOPYOU)

        /** PAL Express Limited. */
        @JvmField val PALEXPRESS: ShipmentCarrier = ShipmentCarrier("PALEXPRESS", Known.PALEXPRESS)

        /** dhl Singapore. */
        @JvmField val DHL_SG: ShipmentCarrier = ShipmentCarrier("DHL_SG", Known.DHL_SG)

        /** WeDo Logistics. */
        @JvmField val CN_WEDO: ShipmentCarrier = ShipmentCarrier("CN_WEDO", Known.CN_WEDO)

        /** Fulfillme. */
        @JvmField val FULFILLME: ShipmentCarrier = ShipmentCarrier("FULFILLME", Known.FULFILLME)

        /** DPD delistrack. */
        @JvmField
        val DPD_DELISTRACK: ShipmentCarrier =
            ShipmentCarrier("DPD_DELISTRACK", Known.DPD_DELISTRACK)

        /** UPS Reference. */
        @JvmField
        val UPS_REFERENCE: ShipmentCarrier = ShipmentCarrier("UPS_REFERENCE", Known.UPS_REFERENCE)

        /** Caribou. */
        @JvmField val CARIBOU: ShipmentCarrier = ShipmentCarrier("CARIBOU", Known.CARIBOU)

        /** Locus courier. */
        @JvmField
        val LOCUS_WEBHOOK: ShipmentCarrier = ShipmentCarrier("LOCUS_WEBHOOK", Known.LOCUS_WEBHOOK)

        /** DSV courier. */
        @JvmField val DSV: ShipmentCarrier = ShipmentCarrier("DSV", Known.DSV)

        /** P2P TrakPak. */
        @JvmField val P2_P_TRC: ShipmentCarrier = ShipmentCarrier("P2P_TRC", Known.P2_P_TRC)

        /** Direct Parcels. */
        @JvmField
        val DIRECTPARCELS: ShipmentCarrier = ShipmentCarrier("DIRECTPARCELS", Known.DIRECTPARCELS)

        /** Nova Poshta (International). */
        @JvmField
        val NOVA_POSHTA_INT: ShipmentCarrier =
            ShipmentCarrier("NOVA_POSHTA_INT", Known.NOVA_POSHTA_INT)

        /** FedEx® Poland Domestic. */
        @JvmField
        val FEDEX_POLAND: ShipmentCarrier = ShipmentCarrier("FEDEX_POLAND", Known.FEDEX_POLAND)

        /** JCEX courier. */
        @JvmField val CN_JCEX: ShipmentCarrier = ShipmentCarrier("CN_JCEX", Known.CN_JCEX)

        /** FAR international. */
        @JvmField
        val FAR_INTERNATIONAL: ShipmentCarrier =
            ShipmentCarrier("FAR_INTERNATIONAL", Known.FAR_INTERNATIONAL)

        /** IDEX courier. */
        @JvmField val IDEXPRESS: ShipmentCarrier = ShipmentCarrier("IDEXPRESS", Known.IDEXPRESS)

        /** GANGBAO Supplychain. */
        @JvmField val GANGBAO: ShipmentCarrier = ShipmentCarrier("GANGBAO", Known.GANGBAO)

        /** Neway Transport. */
        @JvmField val NEWAY: ShipmentCarrier = ShipmentCarrier("NEWAY", Known.NEWAY)

        /** PostNL International. */
        @JvmField
        val POSTNL_INT_3_S: ShipmentCarrier =
            ShipmentCarrier("POSTNL_INT_3_S", Known.POSTNL_INT_3_S)

        /** RPX Indonesia. */
        @JvmField val RPX_ID: ShipmentCarrier = ShipmentCarrier("RPX_ID", Known.RPX_ID)

        /** Designer Transport. */
        @JvmField
        val DESIGNERTRANSPORT_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("DESIGNERTRANSPORT_WEBHOOK", Known.DESIGNERTRANSPORT_WEBHOOK)

        /** GLS Slovenia. */
        @JvmField val GLS_SLOVEN: ShipmentCarrier = ShipmentCarrier("GLS_SLOVEN", Known.GLS_SLOVEN)

        /** Parcelled.in. */
        @JvmField
        val PARCELLED_IN: ShipmentCarrier = ShipmentCarrier("PARCELLED_IN", Known.PARCELLED_IN)

        /** GSI EXPRESS. */
        @JvmField
        val GSI_EXPRESS: ShipmentCarrier = ShipmentCarrier("GSI_EXPRESS", Known.GSI_EXPRESS)

        /** Con-way Freight. */
        @JvmField val CON_WAY: ShipmentCarrier = ShipmentCarrier("CON_WAY", Known.CON_WAY)

        /** Brouwer Transport en Logistiek. */
        @JvmField
        val BROUWER_TRANSPORT: ShipmentCarrier =
            ShipmentCarrier("BROUWER_TRANSPORT", Known.BROUWER_TRANSPORT)

        /** Captain Express International. */
        @JvmField val CPEX: ShipmentCarrier = ShipmentCarrier("CPEX", Known.CPEX)

        /** Israel Post. */
        @JvmField
        val ISRAEL_POST: ShipmentCarrier = ShipmentCarrier("ISRAEL_POST", Known.ISRAEL_POST)

        /** DTDC India. */
        @JvmField val DTDC_IN: ShipmentCarrier = ShipmentCarrier("DTDC_IN", Known.DTDC_IN)

        /** PTT Post. */
        @JvmField val PTT_POST: ShipmentCarrier = ShipmentCarrier("PTT_POST", Known.PTT_POST)

        /** Ximex Delivery Express. */
        @JvmField
        val XDE_WEBHOOK: ShipmentCarrier = ShipmentCarrier("XDE_WEBHOOK", Known.XDE_WEBHOOK)

        /** Tolos courier. */
        @JvmField val TOLOS: ShipmentCarrier = ShipmentCarrier("TOLOS", Known.TOLOS)

        /** Giao hàng nhanh. */
        @JvmField val GIAO_HANG: ShipmentCarrier = ShipmentCarrier("GIAO_HANG", Known.GIAO_HANG)

        /** Geodis E-space. */
        @JvmField
        val GEODIS_ESPACE: ShipmentCarrier = ShipmentCarrier("GEODIS_ESPACE", Known.GEODIS_ESPACE)

        /** Magyar Post. */
        @JvmField val MAGYAR_HU: ShipmentCarrier = ShipmentCarrier("MAGYAR_HU", Known.MAGYAR_HU)

        /** DoorDash. */
        @JvmField
        val DOORDASH_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("DOORDASH_WEBHOOK", Known.DOORDASH_WEBHOOK)

        /** Tiki shipment. */
        @JvmField val TIKI_ID: ShipmentCarrier = ShipmentCarrier("TIKI_ID", Known.TIKI_ID)

        /** CJ Logistics International(Hong Kong). */
        @JvmField
        val CJ_HK_INTERNATIONAL: ShipmentCarrier =
            ShipmentCarrier("CJ_HK_INTERNATIONAL", Known.CJ_HK_INTERNATIONAL)

        /** Star Track Express. */
        @JvmField
        val STAR_TRACK_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("STAR_TRACK_EXPRESS", Known.STAR_TRACK_EXPRESS)

        /** Helthjem. */
        @JvmField val HELTHJEM: ShipmentCarrier = ShipmentCarrier("HELTHJEM", Known.HELTHJEM)

        /** SF International. */
        @JvmField val SFB2_C: ShipmentCarrier = ShipmentCarrier("SFB2C", Known.SFB2_C)

        /** Freightquote by C.H. Robinson. */
        @JvmField
        val FREIGHTQUOTE: ShipmentCarrier = ShipmentCarrier("FREIGHTQUOTE", Known.FREIGHTQUOTE)

        /** Landmark Global Reference. */
        @JvmField
        val LANDMARK_GLOBAL_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("LANDMARK_GLOBAL_REFERENCE", Known.LANDMARK_GLOBAL_REFERENCE)

        /** Parcel2Go. */
        @JvmField val PARCEL2_GO: ShipmentCarrier = ShipmentCarrier("PARCEL2GO", Known.PARCEL2_GO)

        /** Delnext. */
        @JvmField val DELNEXT: ShipmentCarrier = ShipmentCarrier("DELNEXT", Known.DELNEXT)

        /** Red Carpet Logistics. */
        @JvmField val RCL: ShipmentCarrier = ShipmentCarrier("RCL", Known.RCL)

        /** CGS Express. */
        @JvmField
        val CGS_EXPRESS: ShipmentCarrier = ShipmentCarrier("CGS_EXPRESS", Known.CGS_EXPRESS)

        /** Hongkong Post (www.hongkongpost.hk). */
        @JvmField val HK_POST: ShipmentCarrier = ShipmentCarrier("HK_POST", Known.HK_POST)

        /** SAP EXPRESS. */
        @JvmField
        val SAP_EXPRESS: ShipmentCarrier = ShipmentCarrier("SAP_EXPRESS", Known.SAP_EXPRESS)

        /** Parcel Post Singapore. */
        @JvmField
        val PARCELPOST_SG: ShipmentCarrier = ShipmentCarrier("PARCELPOST_SG", Known.PARCELPOST_SG)

        /** HermesWorld UK. */
        @JvmField val HERMES: ShipmentCarrier = ShipmentCarrier("HERMES", Known.HERMES)

        /** Safexpress. */
        @JvmField
        val IND_SAFEEXPRESS: ShipmentCarrier =
            ShipmentCarrier("IND_SAFEEXPRESS", Known.IND_SAFEEXPRESS)

        /** Tophatter Express. */
        @JvmField
        val TOPHATTEREXPRESS: ShipmentCarrier =
            ShipmentCarrier("TOPHATTEREXPRESS", Known.TOPHATTEREXPRESS)

        /** PT MGLOBAL LOGISTICS INDONESIA. */
        @JvmField val MGLOBAL: ShipmentCarrier = ShipmentCarrier("MGLOBAL", Known.MGLOBAL)

        /** Averitt Express. */
        @JvmField val AVERITT: ShipmentCarrier = ShipmentCarrier("AVERITT", Known.AVERITT)

        /** leader. */
        @JvmField val LEADER: ShipmentCarrier = ShipmentCarrier("LEADER", Known.LEADER)

        /** 2ebox courier. */
        @JvmField val _2_EBOX: ShipmentCarrier = ShipmentCarrier("_2EBOX", Known._2_EBOX)

        /** Singapore Speedpost. */
        @JvmField
        val SG_SPEEDPOST: ShipmentCarrier = ShipmentCarrier("SG_SPEEDPOST", Known.SG_SPEEDPOST)

        /** DB Schenker (www.dbschenker.com). */
        @JvmField
        val DBSCHENKER_SE: ShipmentCarrier = ShipmentCarrier("DBSCHENKER_SE", Known.DBSCHENKER_SE)

        /** Israel Post Domestic. */
        @JvmField
        val ISR_POST_DOMESTIC: ShipmentCarrier =
            ShipmentCarrier("ISR_POST_DOMESTIC", Known.ISR_POST_DOMESTIC)

        /** Best Way Parcel. */
        @JvmField
        val BESTWAYPARCEL: ShipmentCarrier = ShipmentCarrier("BESTWAYPARCEL", Known.BESTWAYPARCEL)

        /** asendia_de. */
        @JvmField val ASENDIA_DE: ShipmentCarrier = ShipmentCarrier("ASENDIA_DE", Known.ASENDIA_DE)

        /** nightline_uk. */
        @JvmField
        val NIGHTLINE_UK: ShipmentCarrier = ShipmentCarrier("NIGHTLINE_UK", Known.NIGHTLINE_UK)

        /** taqbin_sg. */
        @JvmField val TAQBIN_SG: ShipmentCarrier = ShipmentCarrier("TAQBIN_SG", Known.TAQBIN_SG)

        /** TCK Express. */
        @JvmField
        val TCK_EXPRESS: ShipmentCarrier = ShipmentCarrier("TCK_EXPRESS", Known.TCK_EXPRESS)

        /** Endeavour Delivery. */
        @JvmField
        val ENDEAVOUR_DELIVERY: ShipmentCarrier =
            ShipmentCarrier("ENDEAVOUR_DELIVERY", Known.ENDEAVOUR_DELIVERY)

        /** Nanjing Woyuan. */
        @JvmField
        val NANJINGWOYUAN: ShipmentCarrier = ShipmentCarrier("NANJINGWOYUAN", Known.NANJINGWOYUAN)

        /** Heppner France. */
        @JvmField val HEPPNER_FR: ShipmentCarrier = ShipmentCarrier("HEPPNER_FR", Known.HEPPNER_FR)

        /** EMPS Express. */
        @JvmField val EMPS_CN: ShipmentCarrier = ShipmentCarrier("EMPS_CN", Known.EMPS_CN)

        /** Fonsen Logistics. */
        @JvmField val FONSEN: ShipmentCarrier = ShipmentCarrier("FONSEN", Known.FONSEN)

        /** Pickrr. */
        @JvmField val PICKRR: ShipmentCarrier = ShipmentCarrier("PICKRR", Known.PICKRR)

        /** APC Overnight Consignment. */
        @JvmField
        val APC_OVERNIGHT_CONNUM: ShipmentCarrier =
            ShipmentCarrier("APC_OVERNIGHT_CONNUM", Known.APC_OVERNIGHT_CONNUM)

        /** Star Track Next Flight. */
        @JvmField
        val STAR_TRACK_NEXT_FLIGHT: ShipmentCarrier =
            ShipmentCarrier("STAR_TRACK_NEXT_FLIGHT", Known.STAR_TRACK_NEXT_FLIGHT)

        /** Shanghai Aqrum Chemical Logistics Co.Ltd. */
        @JvmField val DAJIN: ShipmentCarrier = ShipmentCarrier("DAJIN", Known.DAJIN)

        /** UPS Freight. */
        @JvmField
        val UPS_FREIGHT: ShipmentCarrier = ShipmentCarrier("UPS_FREIGHT", Known.UPS_FREIGHT)

        /** Posta Plus. */
        @JvmField val POSTA_PLUS: ShipmentCarrier = ShipmentCarrier("POSTA_PLUS", Known.POSTA_PLUS)

        /** CEVA LOGISTICS. */
        @JvmField val CEVA: ShipmentCarrier = ShipmentCarrier("CEVA", Known.CEVA)

        /** ANSERX courier. */
        @JvmField val ANSERX: ShipmentCarrier = ShipmentCarrier("ANSERX", Known.ANSERX)

        /** JS EXPRESS. */
        @JvmField val JS_EXPRESS: ShipmentCarrier = ShipmentCarrier("JS_EXPRESS", Known.JS_EXPRESS)

        /** padtf.com. */
        @JvmField val PADTF: ShipmentCarrier = ShipmentCarrier("PADTF", Known.PADTF)

        /** UPS Mail Innovations. */
        @JvmField
        val UPS_MAIL_INNOVATIONS: ShipmentCarrier =
            ShipmentCarrier("UPS_MAIL_INNOVATIONS", Known.UPS_MAIL_INNOVATIONS)

        /** Sunyou Post. */
        @JvmField val SYPOST: ShipmentCarrier = ShipmentCarrier("SYPOST", Known.SYPOST)

        /** Amazon Shipping + Amazon MCF. */
        @JvmField
        val AMAZON_SHIP_MCF: ShipmentCarrier =
            ShipmentCarrier("AMAZON_SHIP_MCF", Known.AMAZON_SHIP_MCF)

        /** Yusen Logistics. */
        @JvmField val YUSEN: ShipmentCarrier = ShipmentCarrier("YUSEN", Known.YUSEN)

        /** Bring. */
        @JvmField val BRING: ShipmentCarrier = ShipmentCarrier("BRING", Known.BRING)

        /** SDA Italy. */
        @JvmField val SDA_IT: ShipmentCarrier = ShipmentCarrier("SDA_IT", Known.SDA_IT)

        /** GBA Services Ltd. */
        @JvmField val GBA: ShipmentCarrier = ShipmentCarrier("GBA", Known.GBA)

        /** Newegg Express. */
        @JvmField
        val NEWEGGEXPRESS: ShipmentCarrier = ShipmentCarrier("NEWEGGEXPRESS", Known.NEWEGGEXPRESS)

        /** Speed Couriers. */
        @JvmField
        val SPEEDCOURIERS_GR: ShipmentCarrier =
            ShipmentCarrier("SPEEDCOURIERS_GR", Known.SPEEDCOURIERS_GR)

        /** forrun Pvt Ltd (Arpatech Venture). */
        @JvmField val FORRUN: ShipmentCarrier = ShipmentCarrier("FORRUN", Known.FORRUN)

        /** Pickupp. */
        @JvmField val PICKUP: ShipmentCarrier = ShipmentCarrier("PICKUP", Known.PICKUP)

        /** ECMS International Logistics Co.. */
        @JvmField val ECMS: ShipmentCarrier = ShipmentCarrier("ECMS", Known.ECMS)

        /** Intelipost (TMS for LATAM). */
        @JvmField val INTELIPOST: ShipmentCarrier = ShipmentCarrier("INTELIPOST", Known.INTELIPOST)

        /** Flash Express. */
        @JvmField
        val FLASHEXPRESS: ShipmentCarrier = ShipmentCarrier("FLASHEXPRESS", Known.FLASHEXPRESS)

        /** STO Express. */
        @JvmField val CN_STO: ShipmentCarrier = ShipmentCarrier("CN_STO", Known.CN_STO)

        /** SEKO Worldwide. */
        @JvmField val SEKO_SFTP: ShipmentCarrier = ShipmentCarrier("SEKO_SFTP", Known.SEKO_SFTP)

        /** Home Delivery Solutions Ltd. */
        @JvmField
        val HOME_DELIVERY_SOLUTIONS: ShipmentCarrier =
            ShipmentCarrier("HOME_DELIVERY_SOLUTIONS", Known.HOME_DELIVERY_SOLUTIONS)

        /** DPD Hungary. */
        @JvmField val DPD_HGRY: ShipmentCarrier = ShipmentCarrier("DPD_HGRY", Known.DPD_HGRY)

        /** Kerry Express (Vietnam) Co Ltd. */
        @JvmField
        val KERRYTTC_VN: ShipmentCarrier = ShipmentCarrier("KERRYTTC_VN", Known.KERRYTTC_VN)

        /** Joying Box. */
        @JvmField val JOYING_BOX: ShipmentCarrier = ShipmentCarrier("JOYING_BOX", Known.JOYING_BOX)

        /** Total Express. */
        @JvmField
        val TOTAL_EXPRESS: ShipmentCarrier = ShipmentCarrier("TOTAL_EXPRESS", Known.TOTAL_EXPRESS)

        /** ZJS International. */
        @JvmField
        val ZJS_EXPRESS: ShipmentCarrier = ShipmentCarrier("ZJS_EXPRESS", Known.ZJS_EXPRESS)

        /** STARKEN couriers. */
        @JvmField val STARKEN: ShipmentCarrier = ShipmentCarrier("STARKEN", Known.STARKEN)

        /** DemandShip. */
        @JvmField val DEMANDSHIP: ShipmentCarrier = ShipmentCarrier("DEMANDSHIP", Known.DEMANDSHIP)

        /** DPEX. */
        @JvmField val CN_DPEX: ShipmentCarrier = ShipmentCarrier("CN_DPEX", Known.CN_DPEX)

        /** AuPost China. */
        @JvmField val AUPOST_CN: ShipmentCarrier = ShipmentCarrier("AUPOST_CN", Known.AUPOST_CN)

        /** Logisters. */
        @JvmField val LOGISTERS: ShipmentCarrier = ShipmentCarrier("LOGISTERS", Known.LOGISTERS)

        /** Global Post. */
        @JvmField
        val GOGLOBALPOST: ShipmentCarrier = ShipmentCarrier("GOGLOBALPOST", Known.GOGLOBALPOST)

        /** GLS Czech Republic. */
        @JvmField val GLS_CZ: ShipmentCarrier = ShipmentCarrier("GLS_CZ", Known.GLS_CZ)

        /** Paack courier. */
        @JvmField
        val PAACK_WEBHOOK: ShipmentCarrier = ShipmentCarrier("PAACK_WEBHOOK", Known.PAACK_WEBHOOK)

        /** Grab courier. */
        @JvmField
        val GRAB_WEBHOOK: ShipmentCarrier = ShipmentCarrier("GRAB_WEBHOOK", Known.GRAB_WEBHOOK)

        /** Parcelpoint. */
        @JvmField
        val PARCELPOINT: ShipmentCarrier = ShipmentCarrier("PARCELPOINT", Known.PARCELPOINT)

        /** iCumulus. */
        @JvmField val ICUMULUS: ShipmentCarrier = ShipmentCarrier("ICUMULUS", Known.ICUMULUS)

        /** DAI Post. */
        @JvmField
        val DAIGLOBALTRACK: ShipmentCarrier =
            ShipmentCarrier("DAIGLOBALTRACK", Known.DAIGLOBALTRACK)

        /** i-parcel. */
        @JvmField
        val GLOBAL_IPARCEL: ShipmentCarrier =
            ShipmentCarrier("GLOBAL_IPARCEL", Known.GLOBAL_IPARCEL)

        /** Yurtici Kargo. */
        @JvmField
        val YURTICI_KARGO: ShipmentCarrier = ShipmentCarrier("YURTICI_KARGO", Known.YURTICI_KARGO)

        /** PayPal Package. */
        @JvmField
        val CN_PAYPAL_PACKAGE: ShipmentCarrier =
            ShipmentCarrier("CN_PAYPAL_PACKAGE", Known.CN_PAYPAL_PACKAGE)

        /** Parcel To Post. */
        @JvmField
        val PARCEL_2_POST: ShipmentCarrier = ShipmentCarrier("PARCEL_2_POST", Known.PARCEL_2_POST)

        /** GLS Italy. */
        @JvmField val GLS_IT: ShipmentCarrier = ShipmentCarrier("GLS_IT", Known.GLS_IT)

        /** PIL Logistics (China) Co.. */
        @JvmField
        val PIL_LOGISTICS: ShipmentCarrier = ShipmentCarrier("PIL_LOGISTICS", Known.PIL_LOGISTICS)

        /** Heppner Internationale Spedition GmbH & Co.. */
        @JvmField val HEPPNER: ShipmentCarrier = ShipmentCarrier("HEPPNER", Known.HEPPNER)

        /** Go!Express and logistics. */
        @JvmField
        val GENERAL_OVERNIGHT: ShipmentCarrier =
            ShipmentCarrier("GENERAL_OVERNIGHT", Known.GENERAL_OVERNIGHT)

        /** Happy 2ThePoint. */
        @JvmField
        val HAPPY2_POINT: ShipmentCarrier = ShipmentCarrier("HAPPY2POINT", Known.HAPPY2_POINT)

        /** Chit Chats. */
        @JvmField val CHITCHATS: ShipmentCarrier = ShipmentCarrier("CHITCHATS", Known.CHITCHATS)

        /** Smooth Couriers. */
        @JvmField val SMOOTH: ShipmentCarrier = ShipmentCarrier("SMOOTH", Known.SMOOTH)

        /** CL E-Logistics Solutions Limited. */
        @JvmField
        val CLE_LOGISTICS: ShipmentCarrier = ShipmentCarrier("CLE_LOGISTICS", Known.CLE_LOGISTICS)

        /** Fiege Logistics. */
        @JvmField val FIEGE: ShipmentCarrier = ShipmentCarrier("FIEGE", Known.FIEGE)

        /** M&X cargo. */
        @JvmField val MX_CARGO: ShipmentCarrier = ShipmentCarrier("MX_CARGO", Known.MX_CARGO)

        /** Ziing Final Mile Inc. */
        @JvmField
        val ZIINGFINALMILE: ShipmentCarrier =
            ShipmentCarrier("ZIINGFINALMILE", Known.ZIINGFINALMILE)

        /** Dayton Freight. */
        @JvmField
        val DAYTON_FREIGHT: ShipmentCarrier =
            ShipmentCarrier("DAYTON_FREIGHT", Known.DAYTON_FREIGHT)

        /** TCS courier. */
        @JvmField val TCS: ShipmentCarrier = ShipmentCarrier("TCS", Known.TCS)

        /** AEX Group. */
        @JvmField val AEX: ShipmentCarrier = ShipmentCarrier("AEX", Known.AEX)

        /** Hermes Germany. */
        @JvmField val HERMES_DE: ShipmentCarrier = ShipmentCarrier("HERMES_DE", Known.HERMES_DE)

        /** Routific. */
        @JvmField
        val ROUTIFIC_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("ROUTIFIC_WEBHOOK", Known.ROUTIFIC_WEBHOOK)

        /** Globavend. */
        @JvmField val GLOBAVEND: ShipmentCarrier = ShipmentCarrier("GLOBAVEND", Known.GLOBAVEND)

        /** CJ Logistics International. */
        @JvmField
        val CJ_LOGISTICS: ShipmentCarrier = ShipmentCarrier("CJ_LOGISTICS", Known.CJ_LOGISTICS)

        /** The Pallet Network. */
        @JvmField
        val PALLET_NETWORK: ShipmentCarrier =
            ShipmentCarrier("PALLET_NETWORK", Known.PALLET_NETWORK)

        /** RAF Philippines. */
        @JvmField val RAF_PH: ShipmentCarrier = ShipmentCarrier("RAF_PH", Known.RAF_PH)

        /** XDP Express. */
        @JvmField val UK_XDP: ShipmentCarrier = ShipmentCarrier("UK_XDP", Known.UK_XDP)

        /** Paper Express. */
        @JvmField
        val PAPER_EXPRESS: ShipmentCarrier = ShipmentCarrier("PAPER_EXPRESS", Known.PAPER_EXPRESS)

        /** La Poste. */
        @JvmField
        val LA_POSTE_SUIVI: ShipmentCarrier =
            ShipmentCarrier("LA_POSTE_SUIVI", Known.LA_POSTE_SUIVI)

        /** Paquetexpress. */
        @JvmField
        val PAQUETEXPRESS: ShipmentCarrier = ShipmentCarrier("PAQUETEXPRESS", Known.PAQUETEXPRESS)

        /** liefery. */
        @JvmField val LIEFERY: ShipmentCarrier = ShipmentCarrier("LIEFERY", Known.LIEFERY)

        /** Streck Transport. */
        @JvmField
        val STRECK_TRANSPORT: ShipmentCarrier =
            ShipmentCarrier("STRECK_TRANSPORT", Known.STRECK_TRANSPORT)

        /** Pony express. */
        @JvmField
        val PONY_EXPRESS: ShipmentCarrier = ShipmentCarrier("PONY_EXPRESS", Known.PONY_EXPRESS)

        /** Always Express. */
        @JvmField
        val ALWAYS_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("ALWAYS_EXPRESS", Known.ALWAYS_EXPRESS)

        /** GBS-Broker. */
        @JvmField val GBS_BROKER: ShipmentCarrier = ShipmentCarrier("GBS_BROKER", Known.GBS_BROKER)

        /** City-Link Express. */
        @JvmField
        val CITYLINK_MY: ShipmentCarrier = ShipmentCarrier("CITYLINK_MY", Known.CITYLINK_MY)

        /** ALLJOY SUPPLY CHAIN. */
        @JvmField val ALLJOY: ShipmentCarrier = ShipmentCarrier("ALLJOY", Known.ALLJOY)

        /** yodel. */
        @JvmField val YODEL: ShipmentCarrier = ShipmentCarrier("YODEL", Known.YODEL)

        /** Yodel Direct. */
        @JvmField val YODEL_DIR: ShipmentCarrier = ShipmentCarrier("YODEL_DIR", Known.YODEL_DIR)

        /** STONE3PL. */
        @JvmField val STONE3_PL: ShipmentCarrier = ShipmentCarrier("STONE3PL", Known.STONE3_PL)

        /** ParcelPal. */
        @JvmField
        val PARCELPAL_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("PARCELPAL_WEBHOOK", Known.PARCELPAL_WEBHOOK)

        /** DHL eCommerce Asia (API). */
        @JvmField
        val DHL_ECOMERCE_ASA: ShipmentCarrier =
            ShipmentCarrier("DHL_ECOMERCE_ASA", Known.DHL_ECOMERCE_ASA)

        /** J&T Express Singapore. */
        @JvmField val SIMPLYPOST: ShipmentCarrier = ShipmentCarrier("SIMPLYPOST", Known.SIMPLYPOST)

        /** Kua Yue Express. */
        @JvmField val KY_EXPRESS: ShipmentCarrier = ShipmentCarrier("KY_EXPRESS", Known.KY_EXPRESS)

        /** shenzhen 1st International Logistics(Group)Co. */
        @JvmField val SHENZHEN: ShipmentCarrier = ShipmentCarrier("SHENZHEN", Known.SHENZHEN)

        /** LaserShip. */
        @JvmField
        val US_LASERSHIP: ShipmentCarrier = ShipmentCarrier("US_LASERSHIP", Known.US_LASERSHIP)

        /** ucexpress. */
        @JvmField val UC_EXPRE: ShipmentCarrier = ShipmentCarrier("UC_EXPRE", Known.UC_EXPRE)

        /** DIDADI Logistics tech. */
        @JvmField val DIDADI: ShipmentCarrier = ShipmentCarrier("DIDADI", Known.DIDADI)

        /** CJ Korea Express. */
        @JvmField val CJ_KR: ShipmentCarrier = ShipmentCarrier("CJ_KR", Known.CJ_KR)

        /** DB Schenker B2B. */
        @JvmField
        val DBSCHENKER_B2_B: ShipmentCarrier =
            ShipmentCarrier("DBSCHENKER_B2B", Known.DBSCHENKER_B2_B)

        /** MXE Express. */
        @JvmField val MXE: ShipmentCarrier = ShipmentCarrier("MXE", Known.MXE)

        /** CAE Delivers. */
        @JvmField
        val CAE_DELIVERS: ShipmentCarrier = ShipmentCarrier("CAE_DELIVERS", Known.CAE_DELIVERS)

        /** PFC Express. */
        @JvmField val PFCEXPRESS: ShipmentCarrier = ShipmentCarrier("PFCEXPRESS", Known.PFCEXPRESS)

        /** Whistl. */
        @JvmField val WHISTL: ShipmentCarrier = ShipmentCarrier("WHISTL", Known.WHISTL)

        /** WePost Sdn Bhd. */
        @JvmField val WEPOST: ShipmentCarrier = ShipmentCarrier("WEPOST", Known.WEPOST)

        /** DHL parcel Spain(www.dhl.com). */
        @JvmField
        val DHL_PARCEL_ES: ShipmentCarrier = ShipmentCarrier("DHL_PARCEL_ES", Known.DHL_PARCEL_ES)

        /** DD Express Courier. */
        @JvmField val DDEXPRESS: ShipmentCarrier = ShipmentCarrier("DDEXPRESS", Known.DDEXPRESS)

        /** Aramex Australia (formerly Fastway AU). */
        @JvmField val ARAMEX_AU: ShipmentCarrier = ShipmentCarrier("ARAMEX_AU", Known.ARAMEX_AU)

        /** Bneed courier. */
        @JvmField val BNEED: ShipmentCarrier = ShipmentCarrier("BNEED", Known.BNEED)

        /** Kerry Express Hong Kong. */
        @JvmField val HK_TGX: ShipmentCarrier = ShipmentCarrier("HK_TGX", Known.HK_TGX)

        /** Latvijas Pasts. */
        @JvmField
        val LATVIJAS_PASTS: ShipmentCarrier =
            ShipmentCarrier("LATVIJAS_PASTS", Known.LATVIJAS_PASTS)

        /** ViaEurope. */
        @JvmField val VIAEUROPE: ShipmentCarrier = ShipmentCarrier("VIAEUROPE", Known.VIAEUROPE)

        /** Correo Uruguayo. */
        @JvmField val CORREO_UY: ShipmentCarrier = ShipmentCarrier("CORREO_UY", Known.CORREO_UY)

        /** Chronopost france (www.chronopost.fr). */
        @JvmField
        val CHRONOPOST_FR: ShipmentCarrier = ShipmentCarrier("CHRONOPOST_FR", Known.CHRONOPOST_FR)

        /** J-Net. */
        @JvmField val J_NET: ShipmentCarrier = ShipmentCarrier("J_NET", Known.J_NET)

        /** 6ls.com. */
        @JvmField val _6_LS: ShipmentCarrier = ShipmentCarrier("_6LS", Known._6_LS)

        /** Belpost. */
        @JvmField
        val BLR_BELPOST: ShipmentCarrier = ShipmentCarrier("BLR_BELPOST", Known.BLR_BELPOST)

        /** BirdSystem. */
        @JvmField val BIRDSYSTEM: ShipmentCarrier = ShipmentCarrier("BIRDSYSTEM", Known.BIRDSYSTEM)

        /** DobroPost. */
        @JvmField val DOBROPOST: ShipmentCarrier = ShipmentCarrier("DOBROPOST", Known.DOBROPOST)

        /** Wahana express (www.wahana.com). */
        @JvmField val WAHANA_ID: ShipmentCarrier = ShipmentCarrier("WAHANA_ID", Known.WAHANA_ID)

        /** Weaship. */
        @JvmField val WEASHIP: ShipmentCarrier = ShipmentCarrier("WEASHIP", Known.WEASHIP)

        /** Sonic Transportation & Logistics. */
        @JvmField val SONICTL: ShipmentCarrier = ShipmentCarrier("SONICTL", Known.SONICTL)

        /** Shenzhen Jinghuada Logistics Co.. */
        @JvmField val KWT: ShipmentCarrier = ShipmentCarrier("KWT", Known.KWT)

        /** AFL LOGISTICS. */
        @JvmField val AFLLOG_FTP: ShipmentCarrier = ShipmentCarrier("AFLLOG_FTP", Known.AFLLOG_FTP)

        /** SkyNet Worldwide Express. */
        @JvmField
        val SKYNET_WORLDWIDE: ShipmentCarrier =
            ShipmentCarrier("SKYNET_WORLDWIDE", Known.SKYNET_WORLDWIDE)

        /** Nova Poshta (novaposhta.ua). */
        @JvmField
        val NOVA_POSHTA: ShipmentCarrier = ShipmentCarrier("NOVA_POSHTA", Known.NOVA_POSHTA)

        /** Seino. */
        @JvmField val SEINO: ShipmentCarrier = ShipmentCarrier("SEINO", Known.SEINO)

        /** SZENDEX. */
        @JvmField val SZENDEX: ShipmentCarrier = ShipmentCarrier("SZENDEX", Known.SZENDEX)

        /** Bpost international. */
        @JvmField val BPOST_INT: ShipmentCarrier = ShipmentCarrier("BPOST_INT", Known.BPOST_INT)

        /** DB Schenker Sweden. */
        @JvmField
        val DBSCHENKER_SV: ShipmentCarrier = ShipmentCarrier("DBSCHENKER_SV", Known.DBSCHENKER_SV)

        /** AO Deutschland. */
        @JvmField
        val AO_DEUTSCHLAND: ShipmentCarrier =
            ShipmentCarrier("AO_DEUTSCHLAND", Known.AO_DEUTSCHLAND)

        /** EU Fleet Solutions. */
        @JvmField
        val EU_FLEET_SOLUTIONS: ShipmentCarrier =
            ShipmentCarrier("EU_FLEET_SOLUTIONS", Known.EU_FLEET_SOLUTIONS)

        /** PCF Final Mile. */
        @JvmField val PCFCORP: ShipmentCarrier = ShipmentCarrier("PCFCORP", Known.PCFCORP)

        /** Link Bridge(BeiJing)international logistics co.. */
        @JvmField val LINKBRIDGE: ShipmentCarrier = ShipmentCarrier("LINKBRIDGE", Known.LINKBRIDGE)

        /** PT Prima Multi Cipta. */
        @JvmField
        val PRIMAMULTICIPTA: ShipmentCarrier =
            ShipmentCarrier("PRIMAMULTICIPTA", Known.PRIMAMULTICIPTA)

        /** Urbanfox. */
        @JvmField val COUREX: ShipmentCarrier = ShipmentCarrier("COUREX", Known.COUREX)

        /** Zajil Express Company. */
        @JvmField
        val ZAJIL_EXPRESS: ShipmentCarrier = ShipmentCarrier("ZAJIL_EXPRESS", Known.ZAJIL_EXPRESS)

        /** CollectCo. */
        @JvmField val COLLECTCO: ShipmentCarrier = ShipmentCarrier("COLLECTCO", Known.COLLECTCO)

        /** J&T EXPRESS MALAYSIA. */
        @JvmField val JTEXPRESS: ShipmentCarrier = ShipmentCarrier("JTEXPRESS", Known.JTEXPRESS)

        /** FedEx® UK. */
        @JvmField val FEDEX_UK: ShipmentCarrier = ShipmentCarrier("FEDEX_UK", Known.FEDEX_UK)

        /** uShip courier. */
        @JvmField val USHIP: ShipmentCarrier = ShipmentCarrier("USHIP", Known.USHIP)

        /** PIXSELL LOGISTICS. */
        @JvmField val PIXSELL: ShipmentCarrier = ShipmentCarrier("PIXSELL", Known.PIXSELL)

        /** Shiptor. */
        @JvmField val SHIPTOR: ShipmentCarrier = ShipmentCarrier("SHIPTOR", Known.SHIPTOR)

        /** CDEK courier. */
        @JvmField val CDEK: ShipmentCarrier = ShipmentCarrier("CDEK", Known.CDEK)

        /** ViettelPost. */
        @JvmField
        val VNM_VIETTELPOST: ShipmentCarrier =
            ShipmentCarrier("VNM_VIETTELPOST", Known.VNM_VIETTELPOST)

        /** CJ Century. */
        @JvmField val CJ_CENTURY: ShipmentCarrier = ShipmentCarrier("CJ_CENTURY", Known.CJ_CENTURY)

        /** GSO(GLS-USA). */
        @JvmField val GSO: ShipmentCarrier = ShipmentCarrier("GSO", Known.GSO)

        /** VIWO IoT. */
        @JvmField val VIWO: ShipmentCarrier = ShipmentCarrier("VIWO", Known.VIWO)

        /** SKYBOX. */
        @JvmField val SKYBOX: ShipmentCarrier = ShipmentCarrier("SKYBOX", Known.SKYBOX)

        /** Kerry TJ Logistics. */
        @JvmField val KERRYTJ: ShipmentCarrier = ShipmentCarrier("KERRYTJ", Known.KERRYTJ)

        /** Nhat Tin Logistics. */
        @JvmField
        val NTLOGISTICS_VN: ShipmentCarrier =
            ShipmentCarrier("NTLOGISTICS_VN", Known.NTLOGISTICS_VN)

        /** lightning monkey. */
        @JvmField val SDH_SCM: ShipmentCarrier = ShipmentCarrier("SDH_SCM", Known.SDH_SCM)

        /** Zinc courier. */
        @JvmField val ZINC: ShipmentCarrier = ShipmentCarrier("ZINC", Known.ZINC)

        /** DPE South Africa. */
        @JvmField
        val DPE_SOUTH_AFRC: ShipmentCarrier =
            ShipmentCarrier("DPE_SOUTH_AFRC", Known.DPE_SOUTH_AFRC)

        /** Czech Post. */
        @JvmField val CESKA_CZ: ShipmentCarrier = ShipmentCarrier("CESKA_CZ", Known.CESKA_CZ)

        /** ACS Courier. */
        @JvmField val ACS_GR: ShipmentCarrier = ShipmentCarrier("ACS_GR", Known.ACS_GR)

        /** DealerSend. */
        @JvmField val DEALERSEND: ShipmentCarrier = ShipmentCarrier("DEALERSEND", Known.DEALERSEND)

        /** Jocom. */
        @JvmField val JOCOM: ShipmentCarrier = ShipmentCarrier("JOCOM", Known.JOCOM)

        /** CSE courier. */
        @JvmField val CSE: ShipmentCarrier = ShipmentCarrier("CSE", Known.CSE)

        /** TForce Final Mile. */
        @JvmField
        val TFORCE_FINALMILE: ShipmentCarrier =
            ShipmentCarrier("TFORCE_FINALMILE", Known.TFORCE_FINALMILE)

        /** ShipGate. */
        @JvmField val SHIP_GATE: ShipmentCarrier = ShipmentCarrier("SHIP_GATE", Known.SHIP_GATE)

        /** SHIPTER. */
        @JvmField val SHIPTER: ShipmentCarrier = ShipmentCarrier("SHIPTER", Known.SHIPTER)

        /** National Sameday. */
        @JvmField
        val NATIONAL_SAMEDAY: ShipmentCarrier =
            ShipmentCarrier("NATIONAL_SAMEDAY", Known.NATIONAL_SAMEDAY)

        /** YunExpress. */
        @JvmField val YUNEXPRESS: ShipmentCarrier = ShipmentCarrier("YUNEXPRESS", Known.YUNEXPRESS)

        /** AliExpress Standard Shipping. */
        @JvmField val CAINIAO: ShipmentCarrier = ShipmentCarrier("CAINIAO", Known.CAINIAO)

        /** DMSMatrix. */
        @JvmField val DMS_MATRIX: ShipmentCarrier = ShipmentCarrier("DMS_MATRIX", Known.DMS_MATRIX)

        /** Directlog (www.directlog.com.br). */
        @JvmField val DIRECTLOG: ShipmentCarrier = ShipmentCarrier("DIRECTLOG", Known.DIRECTLOG)

        /** Asendia USA. */
        @JvmField val ASENDIA_US: ShipmentCarrier = ShipmentCarrier("ASENDIA_US", Known.ASENDIA_US)

        /** 3JMS Logistics. */
        @JvmField
        val _3_JMSLOGISTICS: ShipmentCarrier =
            ShipmentCarrier("_3JMSLOGISTICS", Known._3_JMSLOGISTICS)

        /** LICCARDI EXPRESS COURIER. */
        @JvmField
        val LICCARDI_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("LICCARDI_EXPRESS", Known.LICCARDI_EXPRESS)

        /** SkyPostal. */
        @JvmField val SKY_POSTAL: ShipmentCarrier = ShipmentCarrier("SKY_POSTAL", Known.SKY_POSTAL)

        /** cnwangtong. */
        @JvmField val CNWANGTONG: ShipmentCarrier = ShipmentCarrier("CNWANGTONG", Known.CNWANGTONG)

        /** ostnord denmark. */
        @JvmField
        val POSTNORD_LOGISTICS_DK: ShipmentCarrier =
            ShipmentCarrier("POSTNORD_LOGISTICS_DK", Known.POSTNORD_LOGISTICS_DK)

        /** Logistika. */
        @JvmField val LOGISTIKA: ShipmentCarrier = ShipmentCarrier("LOGISTIKA", Known.LOGISTIKA)

        /** Celeritas Transporte. */
        @JvmField val CELERITAS: ShipmentCarrier = ShipmentCarrier("CELERITAS", Known.CELERITAS)

        /** Pressio. */
        @JvmField val PRESSIODE: ShipmentCarrier = ShipmentCarrier("PRESSIODE", Known.PRESSIODE)

        /** Shree Maruti Courier Services Pvt Ltd. */
        @JvmField
        val SHREE_MARUTI: ShipmentCarrier = ShipmentCarrier("SHREE_MARUTI", Known.SHREE_MARUTI)

        /** Logistic Worldwide Express (LWE Honkong). */
        @JvmField
        val LOGISTICSWORLDWIDE_HK: ShipmentCarrier =
            ShipmentCarrier("LOGISTICSWORLDWIDE_HK", Known.LOGISTICSWORLDWIDE_HK)

        /** eFEx (E-Commerce Fulfillment & Express). */
        @JvmField val EFEX: ShipmentCarrier = ShipmentCarrier("EFEX", Known.EFEX)

        /** Lotte Global Logistics. */
        @JvmField val LOTTE: ShipmentCarrier = ShipmentCarrier("LOTTE", Known.LOTTE)

        /** Lone Star Overnight. */
        @JvmField val LONESTAR: ShipmentCarrier = ShipmentCarrier("LONESTAR", Known.LONESTAR)

        /** Aprisa Express. */
        @JvmField
        val APRISAEXPRESS: ShipmentCarrier = ShipmentCarrier("APRISAEXPRESS", Known.APRISAEXPRESS)

        /** BEL North Russia. */
        @JvmField val BEL_RS: ShipmentCarrier = ShipmentCarrier("BEL_RS", Known.BEL_RS)

        /** OSM Worldwide. */
        @JvmField
        val OSM_WORLDWIDE: ShipmentCarrier = ShipmentCarrier("OSM_WORLDWIDE", Known.OSM_WORLDWIDE)

        /** Westgate Global. */
        @JvmField
        val WESTGATE_GL: ShipmentCarrier = ShipmentCarrier("WESTGATE_GL", Known.WESTGATE_GL)

        /** Fasttrack. */
        @JvmField val FASTRACK: ShipmentCarrier = ShipmentCarrier("FASTRACK", Known.FASTRACK)

        /** DTD Express. */
        @JvmField val DTD_EXPR: ShipmentCarrier = ShipmentCarrier("DTD_EXPR", Known.DTD_EXPR)

        /** AlfaTrex. */
        @JvmField val ALFATREX: ShipmentCarrier = ShipmentCarrier("ALFATREX", Known.ALFATREX)

        /** ProMed Delivery. */
        @JvmField
        val PROMEDDELIVERY: ShipmentCarrier =
            ShipmentCarrier("PROMEDDELIVERY", Known.PROMEDDELIVERY)

        /** Thabit Logistics. */
        @JvmField
        val THABIT_LOGISTICS: ShipmentCarrier =
            ShipmentCarrier("THABIT_LOGISTICS", Known.THABIT_LOGISTICS)

        /** HCT LOGISTICS CO.LTD.. */
        @JvmField
        val HCT_LOGISTICS: ShipmentCarrier = ShipmentCarrier("HCT_LOGISTICS", Known.HCT_LOGISTICS)

        /** Carry-Flap Co.. */
        @JvmField val CARRY_FLAP: ShipmentCarrier = ShipmentCarrier("CARRY_FLAP", Known.CARRY_FLAP)

        /** Old Dominion Freight Line. */
        @JvmField
        val US_OLD_DOMINION: ShipmentCarrier =
            ShipmentCarrier("US_OLD_DOMINION", Known.US_OLD_DOMINION)

        /** ANICAM BOX EXPRESS. */
        @JvmField val ANICAM_BOX: ShipmentCarrier = ShipmentCarrier("ANICAM_BOX", Known.ANICAM_BOX)

        /** WanbExpress. */
        @JvmField
        val WANBEXPRESS: ShipmentCarrier = ShipmentCarrier("WANBEXPRESS", Known.WANBEXPRESS)

        /** An Post. */
        @JvmField val AN_POST: ShipmentCarrier = ShipmentCarrier("AN_POST", Known.AN_POST)

        /** DPD Local. */
        @JvmField val DPD_LOCAL: ShipmentCarrier = ShipmentCarrier("DPD_LOCAL", Known.DPD_LOCAL)

        /** Stallion Express. */
        @JvmField
        val STALLIONEXPRESS: ShipmentCarrier =
            ShipmentCarrier("STALLIONEXPRESS", Known.STALLIONEXPRESS)

        /** RaidereX. */
        @JvmField val RAIDEREX: ShipmentCarrier = ShipmentCarrier("RAIDEREX", Known.RAIDEREX)

        /** ShopfansRU LLC. */
        @JvmField val SHOPFANS: ShipmentCarrier = ShipmentCarrier("SHOPFANS", Known.SHOPFANS)

        /** Kyungdong Parcel. */
        @JvmField
        val KYUNGDONG_PARCEL: ShipmentCarrier =
            ShipmentCarrier("KYUNGDONG_PARCEL", Known.KYUNGDONG_PARCEL)

        /** Champion Logistics. */
        @JvmField
        val CHAMPION_LOGISTICS: ShipmentCarrier =
            ShipmentCarrier("CHAMPION_LOGISTICS", Known.CHAMPION_LOGISTICS)

        /** PICK UPP (Singapore). */
        @JvmField
        val PICKUPP_SGP: ShipmentCarrier = ShipmentCarrier("PICKUPP_SGP", Known.PICKUPP_SGP)

        /** Morning Express. */
        @JvmField
        val MORNING_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("MORNING_EXPRESS", Known.MORNING_EXPRESS)

        /** NACEX. */
        @JvmField val NACEX: ShipmentCarrier = ShipmentCarrier("NACEX", Known.NACEX)

        /** SortHub courier. */
        @JvmField
        val THENILE_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("THENILE_WEBHOOK", Known.THENILE_WEBHOOK)

        /** Holisol. */
        @JvmField val HOLISOL: ShipmentCarrier = ShipmentCarrier("HOLISOL", Known.HOLISOL)

        /** LBC EXPRESS INC.. */
        @JvmField
        val LBCEXPRESS_FTP: ShipmentCarrier =
            ShipmentCarrier("LBCEXPRESS_FTP", Known.LBCEXPRESS_FTP)

        /** KURASI. */
        @JvmField val KURASI: ShipmentCarrier = ShipmentCarrier("KURASI", Known.KURASI)

        /** USF Reddaway. */
        @JvmField
        val USF_REDDAWAY: ShipmentCarrier = ShipmentCarrier("USF_REDDAWAY", Known.USF_REDDAWAY)

        /** APG eCommerce Solutions. */
        @JvmField val APG: ShipmentCarrier = ShipmentCarrier("APG", Known.APG)

        /** BoxC courier. */
        @JvmField val CN_BOXC: ShipmentCarrier = ShipmentCarrier("CN_BOXC", Known.CN_BOXC)

        /** ECOSCOOTING. */
        @JvmField
        val ECOSCOOTING: ShipmentCarrier = ShipmentCarrier("ECOSCOOTING", Known.ECOSCOOTING)

        /** Mainway. */
        @JvmField val MAINWAY: ShipmentCarrier = ShipmentCarrier("MAINWAY", Known.MAINWAY)

        /** Paperfly Private Limited. */
        @JvmField val PAPERFLY: ShipmentCarrier = ShipmentCarrier("PAPERFLY", Known.PAPERFLY)

        /** Hound Express. */
        @JvmField
        val HOUNDEXPRESS: ShipmentCarrier = ShipmentCarrier("HOUNDEXPRESS", Known.HOUNDEXPRESS)

        /** Boxberry courier. */
        @JvmField val BOX_BERRY: ShipmentCarrier = ShipmentCarrier("BOX_BERRY", Known.BOX_BERRY)

        /** EP-Box courier. */
        @JvmField val EP_BOX: ShipmentCarrier = ShipmentCarrier("EP_BOX", Known.EP_BOX)

        /** Plus UK Logistics. */
        @JvmField
        val PLUS_LOG_UK: ShipmentCarrier = ShipmentCarrier("PLUS_LOG_UK", Known.PLUS_LOG_UK)

        /** Fulfilla. */
        @JvmField val FULFILLA: ShipmentCarrier = ShipmentCarrier("FULFILLA", Known.FULFILLA)

        /** ASE KARGO. */
        @JvmField val ASE: ShipmentCarrier = ShipmentCarrier("ASE", Known.ASE)

        /** MailPlus. */
        @JvmField val MAIL_PLUS: ShipmentCarrier = ShipmentCarrier("MAIL_PLUS", Known.MAIL_PLUS)

        /** XPO logistics. */
        @JvmField
        val XPO_LOGISTICS: ShipmentCarrier = ShipmentCarrier("XPO_LOGISTICS", Known.XPO_LOGISTICS)

        /** wnDirect. */
        @JvmField val WNDIRECT: ShipmentCarrier = ShipmentCarrier("WNDIRECT", Known.WNDIRECT)

        /** Cloudwish Asia. */
        @JvmField
        val CLOUDWISH_ASIA: ShipmentCarrier =
            ShipmentCarrier("CLOUDWISH_ASIA", Known.CLOUDWISH_ASIA)

        /** Zeleris. */
        @JvmField val ZELERIS: ShipmentCarrier = ShipmentCarrier("ZELERIS", Known.ZELERIS)

        /** Gio Express. */
        @JvmField
        val GIO_EXPRESS: ShipmentCarrier = ShipmentCarrier("GIO_EXPRESS", Known.GIO_EXPRESS)

        /** OCS WORLDWIDE. */
        @JvmField
        val OCS_WORLDWIDE: ShipmentCarrier = ShipmentCarrier("OCS_WORLDWIDE", Known.OCS_WORLDWIDE)

        /** ARK Logistics. */
        @JvmField
        val ARK_LOGISTICS: ShipmentCarrier = ShipmentCarrier("ARK_LOGISTICS", Known.ARK_LOGISTICS)

        /** Aquiline. */
        @JvmField val AQUILINE: ShipmentCarrier = ShipmentCarrier("AQUILINE", Known.AQUILINE)

        /** Pilot Freight Services. */
        @JvmField
        val PILOT_FREIGHT: ShipmentCarrier = ShipmentCarrier("PILOT_FREIGHT", Known.PILOT_FREIGHT)

        /** Qwintry Logistics. */
        @JvmField val QWINTRY: ShipmentCarrier = ShipmentCarrier("QWINTRY", Known.QWINTRY)

        /** Danske Fragtaend. */
        @JvmField
        val DANSKE_FRAGT: ShipmentCarrier = ShipmentCarrier("DANSKE_FRAGT", Known.DANSKE_FRAGT)

        /** Carriers courier. */
        @JvmField val CARRIERS: ShipmentCarrier = ShipmentCarrier("CARRIERS", Known.CARRIERS)

        /** Rivo (Air canada). */
        @JvmField
        val AIR_CANADA_GLOBAL: ShipmentCarrier =
            ShipmentCarrier("AIR_CANADA_GLOBAL", Known.AIR_CANADA_GLOBAL)

        /** PRESIDENT TRANSNET CORP. */
        @JvmField
        val PRESIDENT_TRANS: ShipmentCarrier =
            ShipmentCarrier("PRESIDENT_TRANS", Known.PRESIDENT_TRANS)

        /** STEP FORWARD FREIGHT SERVICE CO LTD. */
        @JvmField
        val STEPFORWARDFS: ShipmentCarrier = ShipmentCarrier("STEPFORWARDFS", Known.STEPFORWARDFS)

        /** Skynet UK. */
        @JvmField val SKYNET_UK: ShipmentCarrier = ShipmentCarrier("SKYNET_UK", Known.SKYNET_UK)

        /** PITT OHIO. */
        @JvmField val PITTOHIO: ShipmentCarrier = ShipmentCarrier("PITTOHIO", Known.PITTOHIO)

        /** Correos Express. */
        @JvmField
        val CORREOS_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("CORREOS_EXPRESS", Known.CORREOS_EXPRESS)

        /** RL Carriers. */
        @JvmField val RL_US: ShipmentCarrier = ShipmentCarrier("RL_US", Known.RL_US)

        /** Destiny Transportation. */
        @JvmField val DESTINY: ShipmentCarrier = ShipmentCarrier("DESTINY", Known.DESTINY)

        /** Yodel (www.yodel.co.uk). */
        @JvmField val UK_YODEL: ShipmentCarrier = ShipmentCarrier("UK_YODEL", Known.UK_YODEL)

        /** CometTech. */
        @JvmField val COMET_TECH: ShipmentCarrier = ShipmentCarrier("COMET_TECH", Known.COMET_TECH)

        /** DHL Parcel Russia. */
        @JvmField
        val DHL_PARCEL_RU: ShipmentCarrier = ShipmentCarrier("DHL_PARCEL_RU", Known.DHL_PARCEL_RU)

        /** TNT Reference. */
        @JvmField val TNT_REFR: ShipmentCarrier = ShipmentCarrier("TNT_REFR", Known.TNT_REFR)

        /** Shree Anjani Courier. */
        @JvmField
        val SHREE_ANJANI_COURIER: ShipmentCarrier =
            ShipmentCarrier("SHREE_ANJANI_COURIER", Known.SHREE_ANJANI_COURIER)

        /** Mikropakket Belgium. */
        @JvmField
        val MIKROPAKKET_BE: ShipmentCarrier =
            ShipmentCarrier("MIKROPAKKET_BE", Known.MIKROPAKKET_BE)

        /** RETS express. */
        @JvmField
        val ETS_EXPRESS: ShipmentCarrier = ShipmentCarrier("ETS_EXPRESS", Known.ETS_EXPRESS)

        /** Colis Privé. */
        @JvmField
        val COLIS_PRIVE: ShipmentCarrier = ShipmentCarrier("COLIS_PRIVE", Known.COLIS_PRIVE)

        /** Yunda Express. */
        @JvmField val CN_YUNDA: ShipmentCarrier = ShipmentCarrier("CN_YUNDA", Known.CN_YUNDA)

        /** AAA Cooper. */
        @JvmField val AAA_COOPER: ShipmentCarrier = ShipmentCarrier("AAA_COOPER", Known.AAA_COOPER)

        /** Rocket Parcel International. */
        @JvmField
        val ROCKET_PARCEL: ShipmentCarrier = ShipmentCarrier("ROCKET_PARCEL", Known.ROCKET_PARCEL)

        /** 360 Lion Express. */
        @JvmField val _360_LION: ShipmentCarrier = ShipmentCarrier("_360LION", Known._360_LION)

        /** PANDU. */
        @JvmField val PANDU: ShipmentCarrier = ShipmentCarrier("PANDU", Known.PANDU)

        /** PROFESSIONAL COURIERS. */
        @JvmField
        val PROFESSIONAL_COURIERS: ShipmentCarrier =
            ShipmentCarrier("PROFESSIONAL_COURIERS", Known.PROFESSIONAL_COURIERS)

        /** FLYTEXPRESS. */
        @JvmField
        val FLYTEXPRESS: ShipmentCarrier = ShipmentCarrier("FLYTEXPRESS", Known.FLYTEXPRESS)

        /** LOGISTICSWORLDWIDE MY. */
        @JvmField
        val LOGISTICSWORLDWIDE_MY: ShipmentCarrier =
            ShipmentCarrier("LOGISTICSWORLDWIDE_MY", Known.LOGISTICSWORLDWIDE_MY)

        /** CORREOS DE ESPANA. */
        @JvmField
        val CORREOS_DE_ESPANA: ShipmentCarrier =
            ShipmentCarrier("CORREOS_DE_ESPANA", Known.CORREOS_DE_ESPANA)

        /** IMX. */
        @JvmField val IMX: ShipmentCarrier = ShipmentCarrier("IMX", Known.IMX)

        /** FOUR PX EXPRESS. */
        @JvmField
        val FOUR_PX_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("FOUR_PX_EXPRESS", Known.FOUR_PX_EXPRESS)

        /** XPRESSBEES. */
        @JvmField val XPRESSBEES: ShipmentCarrier = ShipmentCarrier("XPRESSBEES", Known.XPRESSBEES)

        /** pickupp_vnm. */
        @JvmField
        val PICKUPP_VNM: ShipmentCarrier = ShipmentCarrier("PICKUPP_VNM", Known.PICKUPP_VNM)

        /** startrack_express. */
        @JvmField
        val STARTRACK_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("STARTRACK_EXPRESS", Known.STARTRACK_EXPRESS)

        /** fr_colissimo. */
        @JvmField
        val FR_COLISSIMO: ShipmentCarrier = ShipmentCarrier("FR_COLISSIMO", Known.FR_COLISSIMO)

        /** nacex_spain_reference. */
        @JvmField
        val NACEX_SPAIN_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("NACEX_SPAIN_REFERENCE", Known.NACEX_SPAIN_REFERENCE)

        /** dhl_supply_chain_au. */
        @JvmField
        val DHL_SUPPLY_CHAIN_AU: ShipmentCarrier =
            ShipmentCarrier("DHL_SUPPLY_CHAIN_AU", Known.DHL_SUPPLY_CHAIN_AU)

        /** Eshipping. */
        @JvmField val ESHIPPING: ShipmentCarrier = ShipmentCarrier("ESHIPPING", Known.ESHIPPING)

        /** SHREE TIRUPATI COURIER SERVICES PVT. LTD.. */
        @JvmField
        val SHREETIRUPATI: ShipmentCarrier = ShipmentCarrier("SHREETIRUPATI", Known.SHREETIRUPATI)

        /** HX Express. */
        @JvmField val HX_EXPRESS: ShipmentCarrier = ShipmentCarrier("HX_EXPRESS", Known.HX_EXPRESS)

        /** INDOPAKET. */
        @JvmField val INDOPAKET: ShipmentCarrier = ShipmentCarrier("INDOPAKET", Known.INDOPAKET)

        /** 17 Post Service. */
        @JvmField val CN_17_POST: ShipmentCarrier = ShipmentCarrier("CN_17POST", Known.CN_17_POST)

        /** K1 Express. */
        @JvmField val K1_EXPRESS: ShipmentCarrier = ShipmentCarrier("K1_EXPRESS", Known.K1_EXPRESS)

        /** CJ GLS. */
        @JvmField val CJ_GLS: ShipmentCarrier = ShipmentCarrier("CJ_GLS", Known.CJ_GLS)

        /** GDEX courier. */
        @JvmField val MYS_GDEX: ShipmentCarrier = ShipmentCarrier("MYS_GDEX", Known.MYS_GDEX)

        /** Nationex courier. */
        @JvmField val NATIONEX: ShipmentCarrier = ShipmentCarrier("NATIONEX", Known.NATIONEX)

        /** Anjun couriers. */
        @JvmField val ANJUN: ShipmentCarrier = ShipmentCarrier("ANJUN", Known.ANJUN)

        /** FarGood. */
        @JvmField val FARGOOD: ShipmentCarrier = ShipmentCarrier("FARGOOD", Known.FARGOOD)

        /** SMG Direct. */
        @JvmField
        val SMG_EXPRESS: ShipmentCarrier = ShipmentCarrier("SMG_EXPRESS", Known.SMG_EXPRESS)

        /** RZY Express. */
        @JvmField val RZYEXPRESS: ShipmentCarrier = ShipmentCarrier("RZYEXPRESS", Known.RZYEXPRESS)

        /** Southeastern Freight Lines. */
        @JvmField val SEFL: ShipmentCarrier = ShipmentCarrier("SEFL", Known.SEFL)

        /** TNT-Click Italy. */
        @JvmField
        val TNT_CLICK_IT: ShipmentCarrier = ShipmentCarrier("TNT_CLICK_IT", Known.TNT_CLICK_IT)

        /** Haidaibao. */
        @JvmField val HDB: ShipmentCarrier = ShipmentCarrier("HDB", Known.HDB)

        /** Hipshipper. */
        @JvmField val HIPSHIPPER: ShipmentCarrier = ShipmentCarrier("HIPSHIPPER", Known.HIPSHIPPER)

        /** RPX Logistics. */
        @JvmField
        val RPXLOGISTICS: ShipmentCarrier = ShipmentCarrier("RPXLOGISTICS", Known.RPXLOGISTICS)

        /** Kuehne + Nagel. */
        @JvmField val KUEHNE: ShipmentCarrier = ShipmentCarrier("KUEHNE", Known.KUEHNE)

        /** Nexive (TNT Post Italy). */
        @JvmField val IT_NEXIVE: ShipmentCarrier = ShipmentCarrier("IT_NEXIVE", Known.IT_NEXIVE)

        /** PTS courier. */
        @JvmField val PTS: ShipmentCarrier = ShipmentCarrier("PTS", Known.PTS)

        /** Swiss Post FTP. */
        @JvmField
        val SWISS_POST_FTP: ShipmentCarrier =
            ShipmentCarrier("SWISS_POST_FTP", Known.SWISS_POST_FTP)

        /** Fastrak Services. */
        @JvmField
        val FASTRK_SERV: ShipmentCarrier = ShipmentCarrier("FASTRK_SERV", Known.FASTRK_SERV)

        /** 4-72 Entregando. */
        @JvmField val _4_72: ShipmentCarrier = ShipmentCarrier("_4_72", Known._4_72)

        /** YRC courier. */
        @JvmField val US_YRC: ShipmentCarrier = ShipmentCarrier("US_YRC", Known.US_YRC)

        /** PostNL International 3S. */
        @JvmField
        val POSTNL_INTL_3_S: ShipmentCarrier =
            ShipmentCarrier("POSTNL_INTL_3S", Known.POSTNL_INTL_3_S)

        /** Yilian (Elian) Supply Chain. */
        @JvmField val ELIAN_POST: ShipmentCarrier = ShipmentCarrier("ELIAN_POST", Known.ELIAN_POST)

        /** Cubyn. */
        @JvmField val CUBYN: ShipmentCarrier = ShipmentCarrier("CUBYN", Known.CUBYN)

        /** Saudi Post. */
        @JvmField
        val SAU_SAUDI_POST: ShipmentCarrier =
            ShipmentCarrier("SAU_SAUDI_POST", Known.SAU_SAUDI_POST)

        /** ABX Express. */
        @JvmField
        val ABXEXPRESS_MY: ShipmentCarrier = ShipmentCarrier("ABXEXPRESS_MY", Known.ABXEXPRESS_MY)

        /** HUAHANG EXPRESS. */
        @JvmField
        val HUAHAN_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("HUAHAN_EXPRESS", Known.HUAHAN_EXPRESS)

        /** Eshun international Logistic. */
        @JvmField
        val ZES_EXPRESS: ShipmentCarrier = ShipmentCarrier("ZES_EXPRESS", Known.ZES_EXPRESS)

        /** ZeptoExpress. */
        @JvmField
        val ZEPTO_EXPRESS: ShipmentCarrier = ShipmentCarrier("ZEPTO_EXPRESS", Known.ZEPTO_EXPRESS)

        /** Skynet World Wide Express South Africa. */
        @JvmField val SKYNET_ZA: ShipmentCarrier = ShipmentCarrier("SKYNET_ZA", Known.SKYNET_ZA)

        /** Zeek2Door. */
        @JvmField
        val ZEEK_2_DOOR: ShipmentCarrier = ShipmentCarrier("ZEEK_2_DOOR", Known.ZEEK_2_DOOR)

        /** Blink. */
        @JvmField
        val BLINKLASTMILE: ShipmentCarrier = ShipmentCarrier("BLINKLASTMILE", Known.BLINKLASTMILE)

        /** UkrPoshta. */
        @JvmField val POSTA_UKR: ShipmentCarrier = ShipmentCarrier("POSTA_UKR", Known.POSTA_UKR)

        /** C.H. Robinson Worldwide. */
        @JvmField val CHROBINSON: ShipmentCarrier = ShipmentCarrier("CHROBINSON", Known.CHROBINSON)

        /** Post56. */
        @JvmField val CN_POST56: ShipmentCarrier = ShipmentCarrier("CN_POST56", Known.CN_POST56)

        /** Courant Plus. */
        @JvmField
        val COURANT_PLUS: ShipmentCarrier = ShipmentCarrier("COURANT_PLUS", Known.COURANT_PLUS)

        /** Scudex Express. */
        @JvmField
        val SCUDEX_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("SCUDEX_EXPRESS", Known.SCUDEX_EXPRESS)

        /** ShipEntegra. */
        @JvmField
        val SHIPENTEGRA: ShipmentCarrier = ShipmentCarrier("SHIPENTEGRA", Known.SHIPENTEGRA)

        /** B2C courier Europe. */
        @JvmField
        val B_TWO_C_EUROPE: ShipmentCarrier =
            ShipmentCarrier("B_TWO_C_EUROPE", Known.B_TWO_C_EUROPE)

        /** Cope Sensitive Freight. */
        @JvmField val COPE: ShipmentCarrier = ShipmentCarrier("COPE", Known.COPE)

        /** Gati-KWE. */
        @JvmField val IND_GATI: ShipmentCarrier = ShipmentCarrier("IND_GATI", Known.IND_GATI)

        /** WishPost. */
        @JvmField
        val CN_WISHPOST: ShipmentCarrier = ShipmentCarrier("CN_WISHPOST", Known.CN_WISHPOST)

        /** NACEX Spain. */
        @JvmField val NACEX_ES: ShipmentCarrier = ShipmentCarrier("NACEX_ES", Known.NACEX_ES)

        /** TAQBIN Hong Kong. */
        @JvmField val TAQBIN_HK: ShipmentCarrier = ShipmentCarrier("TAQBIN_HK", Known.TAQBIN_HK)

        /** GlobalTranz. */
        @JvmField
        val GLOBALTRANZ: ShipmentCarrier = ShipmentCarrier("GLOBALTRANZ", Known.GLOBALTRANZ)

        /** Qingdao HKD International Logistics. */
        @JvmField val HKD: ShipmentCarrier = ShipmentCarrier("HKD", Known.HKD)

        /** BJS Distribution courier. */
        @JvmField
        val BJSHOMEDELIVERY: ShipmentCarrier =
            ShipmentCarrier("BJSHOMEDELIVERY", Known.BJSHOMEDELIVERY)

        /** Omniva. */
        @JvmField val OMNIVA: ShipmentCarrier = ShipmentCarrier("OMNIVA", Known.OMNIVA)

        /** Sutton Transport. */
        @JvmField val SUTTON: ShipmentCarrier = ShipmentCarrier("SUTTON", Known.SUTTON)

        /** Panther Reference. */
        @JvmField
        val PANTHER_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("PANTHER_REFERENCE", Known.PANTHER_REFERENCE)

        /** SFC Service. */
        @JvmField val SFCSERVICE: ShipmentCarrier = ShipmentCarrier("SFCSERVICE", Known.SFCSERVICE)

        /** LTL COURIER. */
        @JvmField val LTL: ShipmentCarrier = ShipmentCarrier("LTL", Known.LTL)

        /** Park N Parcel. */
        @JvmField
        val PARKNPARCEL: ShipmentCarrier = ShipmentCarrier("PARKNPARCEL", Known.PARKNPARCEL)

        /** Spring GDS. */
        @JvmField val SPRING_GDS: ShipmentCarrier = ShipmentCarrier("SPRING_GDS", Known.SPRING_GDS)

        /** ECexpress. */
        @JvmField val ECEXPRESS: ShipmentCarrier = ShipmentCarrier("ECEXPRESS", Known.ECEXPRESS)

        /** Interparcel Australia. */
        @JvmField
        val INTERPARCEL_AU: ShipmentCarrier =
            ShipmentCarrier("INTERPARCEL_AU", Known.INTERPARCEL_AU)

        /** Agility. */
        @JvmField val AGILITY: ShipmentCarrier = ShipmentCarrier("AGILITY", Known.AGILITY)

        /** XL Express. */
        @JvmField val XL_EXPRESS: ShipmentCarrier = ShipmentCarrier("XL_EXPRESS", Known.XL_EXPRESS)

        /** Ader couriers. */
        @JvmField val ADERONLINE: ShipmentCarrier = ShipmentCarrier("ADERONLINE", Known.ADERONLINE)

        /** Direct Couriers. */
        @JvmField
        val DIRECTCOURIERS: ShipmentCarrier =
            ShipmentCarrier("DIRECTCOURIERS", Known.DIRECTCOURIERS)

        /** Planzer Group. */
        @JvmField val PLANZER: ShipmentCarrier = ShipmentCarrier("PLANZER", Known.PLANZER)

        /** Sending Transporte Urgente y Comunicacion. */
        @JvmField val SENDING: ShipmentCarrier = ShipmentCarrier("SENDING", Known.SENDING)

        /** Ninjavan Webhook. */
        @JvmField
        val NINJAVAN_WB: ShipmentCarrier = ShipmentCarrier("NINJAVAN_WB", Known.NINJAVAN_WB)

        /** Nationwide Express Courier Services Bhd (www.nationwide.com.my). */
        @JvmField
        val NATIONWIDE_MY: ShipmentCarrier = ShipmentCarrier("NATIONWIDE_MY", Known.NATIONWIDE_MY)

        /** Sendit. */
        @JvmField val SENDIT: ShipmentCarrier = ShipmentCarrier("SENDIT", Known.SENDIT)

        /** Arrow XL. */
        @JvmField val GB_ARROW: ShipmentCarrier = ShipmentCarrier("GB_ARROW", Known.GB_ARROW)

        /** GoJavas. */
        @JvmField
        val IND_GOJAVAS: ShipmentCarrier = ShipmentCarrier("IND_GOJAVAS", Known.IND_GOJAVAS)

        /** Korea Post. */
        @JvmField val KPOST: ShipmentCarrier = ShipmentCarrier("KPOST", Known.KPOST)

        /** DHL Freight. */
        @JvmField
        val DHL_FREIGHT: ShipmentCarrier = ShipmentCarrier("DHL_FREIGHT", Known.DHL_FREIGHT)

        /** Bluecare Express Ltd. */
        @JvmField val BLUECARE: ShipmentCarrier = ShipmentCarrier("BLUECARE", Known.BLUECARE)

        /** jindouyun courier. */
        @JvmField val JINDOUYUN: ShipmentCarrier = ShipmentCarrier("JINDOUYUN", Known.JINDOUYUN)

        /** Trackon Couriers Pvt. Ltd. */
        @JvmField val TRACKON: ShipmentCarrier = ShipmentCarrier("TRACKON", Known.TRACKON)

        /** Tuffnells Parcels Express. */
        @JvmField
        val GB_TUFFNELLS: ShipmentCarrier = ShipmentCarrier("GB_TUFFNELLS", Known.GB_TUFFNELLS)

        /** TRUMPCARD LLC. */
        @JvmField val TRUMPCARD: ShipmentCarrier = ShipmentCarrier("TRUMPCARD", Known.TRUMPCARD)

        /** eTotal Solution Limited. */
        @JvmField val ETOTAL: ShipmentCarrier = ShipmentCarrier("ETOTAL", Known.ETOTAL)

        /** Zeek courier. */
        @JvmField
        val SFPLUS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("SFPLUS_WEBHOOK", Known.SFPLUS_WEBHOOK)

        /** SEKO Logistics. */
        @JvmField
        val SEKOLOGISTICS: ShipmentCarrier = ShipmentCarrier("SEKOLOGISTICS", Known.SEKOLOGISTICS)

        /** Hermes Einrichtungs Service GmbH & Co. KG. */
        @JvmField
        val HERMES_2_MANN_HANDLING: ShipmentCarrier =
            ShipmentCarrier("HERMES_2MANN_HANDLING", Known.HERMES_2_MANN_HANDLING)

        /** DPD Local reference. */
        @JvmField
        val DPD_LOCAL_REF: ShipmentCarrier = ShipmentCarrier("DPD_LOCAL_REF", Known.DPD_LOCAL_REF)

        /** United Delivery Service. */
        @JvmField val UDS: ShipmentCarrier = ShipmentCarrier("UDS", Known.UDS)

        /** Specialised Freight. */
        @JvmField
        val ZA_SPECIALISED_FREIGHT: ShipmentCarrier =
            ShipmentCarrier("ZA_SPECIALISED_FREIGHT", Known.ZA_SPECIALISED_FREIGHT)

        /** Kerry Express Thailand. */
        @JvmField val THA_KERRY: ShipmentCarrier = ShipmentCarrier("THA_KERRY", Known.THA_KERRY)

        /** SEUR International. */
        @JvmField
        val PRT_INT_SEUR: ShipmentCarrier = ShipmentCarrier("PRT_INT_SEUR", Known.PRT_INT_SEUR)

        /** Correios Brazil. */
        @JvmField
        val BRA_CORREIOS: ShipmentCarrier = ShipmentCarrier("BRA_CORREIOS", Known.BRA_CORREIOS)

        /** New Zealand Post. */
        @JvmField val NZ_NZ_POST: ShipmentCarrier = ShipmentCarrier("NZ_NZ_POST", Known.NZ_NZ_POST)

        /** Equick China. */
        @JvmField val CN_EQUICK: ShipmentCarrier = ShipmentCarrier("CN_EQUICK", Known.CN_EQUICK)

        /** Malaysia Post EMS / Pos Laju. */
        @JvmField val MYS_EMS: ShipmentCarrier = ShipmentCarrier("MYS_EMS", Known.MYS_EMS)

        /** Norsk Global. */
        @JvmField val GB_NORSK: ShipmentCarrier = ShipmentCarrier("GB_NORSK", Known.GB_NORSK)

        /** MRW spain. */
        @JvmField val ESP_MRW: ShipmentCarrier = ShipmentCarrier("ESP_MRW", Known.ESP_MRW)

        /** Packlink. */
        @JvmField
        val ESP_PACKLINK: ShipmentCarrier = ShipmentCarrier("ESP_PACKLINK", Known.ESP_PACKLINK)

        /** Kangaroo Worldwide Express. */
        @JvmField
        val KANGAROO_MY: ShipmentCarrier = ShipmentCarrier("KANGAROO_MY", Known.KANGAROO_MY)

        /** RPX Online. */
        @JvmField val RPX: ShipmentCarrier = ShipmentCarrier("RPX", Known.RPX)

        /** XDP Express Reference. */
        @JvmField
        val XDP_UK_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("XDP_UK_REFERENCE", Known.XDP_UK_REFERENCE)

        /** ninja van (www.ninjavan.co). */
        @JvmField
        val NINJAVAN_MY: ShipmentCarrier = ShipmentCarrier("NINJAVAN_MY", Known.NINJAVAN_MY)

        /** Adicional Logistics. */
        @JvmField val ADICIONAL: ShipmentCarrier = ShipmentCarrier("ADICIONAL", Known.ADICIONAL)

        /** Red Carpet Logistics. */
        @JvmField val ROADBULL: ShipmentCarrier = ShipmentCarrier("ROADBULL", Known.ROADBULL)

        /** Yakit courier. */
        @JvmField val YAKIT: ShipmentCarrier = ShipmentCarrier("YAKIT", Known.YAKIT)

        /** MailAmericas. */
        @JvmField
        val MAILAMERICAS: ShipmentCarrier = ShipmentCarrier("MAILAMERICAS", Known.MAILAMERICAS)

        /** Mikropakket. */
        @JvmField
        val MIKROPAKKET: ShipmentCarrier = ShipmentCarrier("MIKROPAKKET", Known.MIKROPAKKET)

        /** Dynamic Logistics. */
        @JvmField val DYNALOGIC: ShipmentCarrier = ShipmentCarrier("DYNALOGIC", Known.DYNALOGIC)

        /** DHL Spain(www.dhl.com). */
        @JvmField val DHL_ES: ShipmentCarrier = ShipmentCarrier("DHL_ES", Known.DHL_ES)

        /** DHL Parcel NL. */
        @JvmField
        val DHL_PARCEL_NL: ShipmentCarrier = ShipmentCarrier("DHL_PARCEL_NL", Known.DHL_PARCEL_NL)

        /** DHL Global Mail Asia (www.dhl.com). */
        @JvmField
        val DHL_GLOBAL_MAIL_ASIA: ShipmentCarrier =
            ShipmentCarrier("DHL_GLOBAL_MAIL_ASIA", Known.DHL_GLOBAL_MAIL_ASIA)

        /** Dawn Wing. */
        @JvmField val DAWN_WING: ShipmentCarrier = ShipmentCarrier("DAWN_WING", Known.DAWN_WING)

        /** Geniki Taxydromiki. */
        @JvmField val GENIKI_GR: ShipmentCarrier = ShipmentCarrier("GENIKI_GR", Known.GENIKI_GR)

        /** hermesworld_uk. */
        @JvmField
        val HERMESWORLD_UK: ShipmentCarrier =
            ShipmentCarrier("HERMESWORLD_UK", Known.HERMESWORLD_UK)

        /** Alphafast (www.alphafast.com). */
        @JvmField val ALPHAFAST: ShipmentCarrier = ShipmentCarrier("ALPHAFAST", Known.ALPHAFAST)

        /** buylogic. */
        @JvmField val BUYLOGIC: ShipmentCarrier = ShipmentCarrier("BUYLOGIC", Known.BUYLOGIC)

        /** Ekart logistics (ekartlogistics.com). */
        @JvmField val EKART: ShipmentCarrier = ShipmentCarrier("EKART", Known.EKART)

        /** mexico senda express. */
        @JvmField val MEX_SENDA: ShipmentCarrier = ShipmentCarrier("MEX_SENDA", Known.MEX_SENDA)

        /** SFC. */
        @JvmField
        val SFC_LOGISTICS: ShipmentCarrier = ShipmentCarrier("SFC_LOGISTICS", Known.SFC_LOGISTICS)

        /** Posta Serbia. */
        @JvmField
        val POST_SERBIA: ShipmentCarrier = ShipmentCarrier("POST_SERBIA", Known.POST_SERBIA)

        /** Delhivery India. */
        @JvmField
        val IND_DELHIVERY: ShipmentCarrier = ShipmentCarrier("IND_DELHIVERY", Known.IND_DELHIVERY)

        /** DPD Germany. */
        @JvmField
        val DE_DPD_DELISTRACK: ShipmentCarrier =
            ShipmentCarrier("DE_DPD_DELISTRACK", Known.DE_DPD_DELISTRACK)

        /** RPD2man Deliveries. */
        @JvmField val RPD2_MAN: ShipmentCarrier = ShipmentCarrier("RPD2MAN", Known.RPD2_MAN)

        /** SF Express (www.sf-express.com). */
        @JvmField
        val CN_SF_EXPRESS: ShipmentCarrier = ShipmentCarrier("CN_SF_EXPRESS", Known.CN_SF_EXPRESS)

        /** Yanwen Logistics. */
        @JvmField val YANWEN: ShipmentCarrier = ShipmentCarrier("YANWEN", Known.YANWEN)

        /** Skynet Malaysia. */
        @JvmField val MYS_SKYNET: ShipmentCarrier = ShipmentCarrier("MYS_SKYNET", Known.MYS_SKYNET)

        /** correos mexico. */
        @JvmField
        val CORREOS_DE_MEXICO: ShipmentCarrier =
            ShipmentCarrier("CORREOS_DE_MEXICO", Known.CORREOS_DE_MEXICO)

        /** CBL Logistica. */
        @JvmField
        val CBL_LOGISTICA: ShipmentCarrier = ShipmentCarrier("CBL_LOGISTICA", Known.CBL_LOGISTICA)

        /** Estafeta (www.estafeta.com). */
        @JvmField
        val MEX_ESTAFETA: ShipmentCarrier = ShipmentCarrier("MEX_ESTAFETA", Known.MEX_ESTAFETA)

        /** Austrian Post (Registered). */
        @JvmField
        val AU_AUSTRIAN_POST: ShipmentCarrier =
            ShipmentCarrier("AU_AUSTRIAN_POST", Known.AU_AUSTRIAN_POST)

        /** Rincos. */
        @JvmField val RINCOS: ShipmentCarrier = ShipmentCarrier("RINCOS", Known.RINCOS)

        /** DHL Netherland. */
        @JvmField val NLD_DHL: ShipmentCarrier = ShipmentCarrier("NLD_DHL", Known.NLD_DHL)

        /** Russian post. */
        @JvmField
        val RUSSIAN_POST: ShipmentCarrier = ShipmentCarrier("RUSSIAN_POST", Known.RUSSIAN_POST)

        /** CouriersPlease (couriersplease.com.au). */
        @JvmField
        val COURIERS_PLEASE: ShipmentCarrier =
            ShipmentCarrier("COURIERS_PLEASE", Known.COURIERS_PLEASE)

        /** PostNord Logistics. */
        @JvmField
        val POSTNORD_LOGISTICS: ShipmentCarrier =
            ShipmentCarrier("POSTNORD_LOGISTICS", Known.POSTNORD_LOGISTICS)

        /** Fedex. */
        @JvmField val FEDEX: ShipmentCarrier = ShipmentCarrier("FEDEX", Known.FEDEX)

        /** DPE Express. */
        @JvmField
        val DPE_EXPRESS: ShipmentCarrier = ShipmentCarrier("DPE_EXPRESS", Known.DPE_EXPRESS)

        /** DPD. */
        @JvmField val DPD: ShipmentCarrier = ShipmentCarrier("DPD", Known.DPD)

        /** ADSone. */
        @JvmField val ADSONE: ShipmentCarrier = ShipmentCarrier("ADSONE", Known.ADSONE)

        /** JNE Express (Jalur Nugraha Ekakurir). */
        @JvmField val IDN_JNE: ShipmentCarrier = ShipmentCarrier("IDN_JNE", Known.IDN_JNE)

        /** The Courier Guy. */
        @JvmField
        val THECOURIERGUY: ShipmentCarrier = ShipmentCarrier("THECOURIERGUY", Known.THECOURIERGUY)

        /** CNE Express. */
        @JvmField val CNEXPS: ShipmentCarrier = ShipmentCarrier("CNEXPS", Known.CNEXPS)

        /** Chronopost Portugal. */
        @JvmField
        val PRT_CHRONOPOST: ShipmentCarrier =
            ShipmentCarrier("PRT_CHRONOPOST", Known.PRT_CHRONOPOST)

        /** Landmark Global. */
        @JvmField
        val LANDMARK_GLOBAL: ShipmentCarrier =
            ShipmentCarrier("LANDMARK_GLOBAL", Known.LANDMARK_GLOBAL)

        /** DHL International. */
        @JvmField
        val IT_DHL_ECOMMERCE: ShipmentCarrier =
            ShipmentCarrier("IT_DHL_ECOMMERCE", Known.IT_DHL_ECOMMERCE)

        /** NACEX Spain. */
        @JvmField val ESP_NACEX: ShipmentCarrier = ShipmentCarrier("ESP_NACEX", Known.ESP_NACEX)

        /** CTT Portugal. */
        @JvmField val PRT_CTT: ShipmentCarrier = ShipmentCarrier("PRT_CTT", Known.PRT_CTT)

        /** Kiala. */
        @JvmField val BE_KIALA: ShipmentCarrier = ShipmentCarrier("BE_KIALA", Known.BE_KIALA)

        /** Asendia UK. */
        @JvmField val ASENDIA_UK: ShipmentCarrier = ShipmentCarrier("ASENDIA_UK", Known.ASENDIA_UK)

        /** TNT global. */
        @JvmField val GLOBAL_TNT: ShipmentCarrier = ShipmentCarrier("GLOBAL_TNT", Known.GLOBAL_TNT)

        /** Iceland Post. */
        @JvmField val POSTUR_IS: ShipmentCarrier = ShipmentCarrier("POSTUR_IS", Known.POSTUR_IS)

        /** eParcel Korea. */
        @JvmField val EPARCEL_KR: ShipmentCarrier = ShipmentCarrier("EPARCEL_KR", Known.EPARCEL_KR)

        /** InPost Paczkomaty. */
        @JvmField
        val INPOST_PACZKOMATY: ShipmentCarrier =
            ShipmentCarrier("INPOST_PACZKOMATY", Known.INPOST_PACZKOMATY)

        /** Poste italiane (www.poste.it). */
        @JvmField
        val IT_POSTE_ITALIA: ShipmentCarrier =
            ShipmentCarrier("IT_POSTE_ITALIA", Known.IT_POSTE_ITALIA)

        /** Bpost (www.bpost.be). */
        @JvmField val BE_BPOST: ShipmentCarrier = ShipmentCarrier("BE_BPOST", Known.BE_BPOST)

        /** Poczta Polska (www.poczta-polska.pl). */
        @JvmField
        val PL_POCZTA_POLSKA: ShipmentCarrier =
            ShipmentCarrier("PL_POCZTA_POLSKA", Known.PL_POCZTA_POLSKA)

        /** Malaysia Post. */
        @JvmField
        val MYS_MYS_POST: ShipmentCarrier = ShipmentCarrier("MYS_MYS_POST", Known.MYS_MYS_POST)

        /** Singapore Post. */
        @JvmField val SG_SG_POST: ShipmentCarrier = ShipmentCarrier("SG_SG_POST", Known.SG_SG_POST)

        /** Thailand Post (www.thailandpost.co.th). */
        @JvmField
        val THA_THAILAND_POST: ShipmentCarrier =
            ShipmentCarrier("THA_THAILAND_POST", Known.THA_THAILAND_POST)

        /** LexShip. */
        @JvmField val LEXSHIP: ShipmentCarrier = ShipmentCarrier("LEXSHIP", Known.LEXSHIP)

        /** Fastway New Zealand. */
        @JvmField val FASTWAY_NZ: ShipmentCarrier = ShipmentCarrier("FASTWAY_NZ", Known.FASTWAY_NZ)

        /** DHL Supply Chain Australia. */
        @JvmField val DHL_AU: ShipmentCarrier = ShipmentCarrier("DHL_AU", Known.DHL_AU)

        /** Cosmetics Now. */
        @JvmField
        val COSTMETICSNOW: ShipmentCarrier = ShipmentCarrier("COSTMETICSNOW", Known.COSTMETICSNOW)

        /** PFL. */
        @JvmField
        val PFLOGISTICS: ShipmentCarrier = ShipmentCarrier("PFLOGISTICS", Known.PFLOGISTICS)

        /** Loomis Express. */
        @JvmField
        val LOOMIS_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("LOOMIS_EXPRESS", Known.LOOMIS_EXPRESS)

        /** GLS Italy. */
        @JvmField val GLS_ITALY: ShipmentCarrier = ShipmentCarrier("GLS_ITALY", Known.GLS_ITALY)

        /** Line Clear Express & Logistics Sdn Bhd. */
        @JvmField val LINE: ShipmentCarrier = ShipmentCarrier("LINE", Known.LINE)

        /** Gel Express Logistik. */
        @JvmField
        val GEL_EXPRESS: ShipmentCarrier = ShipmentCarrier("GEL_EXPRESS", Known.GEL_EXPRESS)

        /** Huodull. */
        @JvmField val HUODULL: ShipmentCarrier = ShipmentCarrier("HUODULL", Known.HUODULL)

        /** Ninja van Singapore. */
        @JvmField
        val NINJAVAN_SG: ShipmentCarrier = ShipmentCarrier("NINJAVAN_SG", Known.NINJAVAN_SG)

        /** Janio Asia. */
        @JvmField val JANIO: ShipmentCarrier = ShipmentCarrier("JANIO", Known.JANIO)

        /** AO Logistics. */
        @JvmField val AO_COURIER: ShipmentCarrier = ShipmentCarrier("AO_COURIER", Known.AO_COURIER)

        /** BRT Bartolini(Sender Reference). */
        @JvmField
        val BRT_IT_SENDER_REF: ShipmentCarrier =
            ShipmentCarrier("BRT_IT_SENDER_REF", Known.BRT_IT_SENDER_REF)

        /** SAILPOST. */
        @JvmField val SAILPOST: ShipmentCarrier = ShipmentCarrier("SAILPOST", Known.SAILPOST)

        /** Lalamove. */
        @JvmField val LALAMOVE: ShipmentCarrier = ShipmentCarrier("LALAMOVE", Known.LALAMOVE)

        /** NEW ZEALAND COURIERS. */
        @JvmField
        val NEWZEALAND_COURIERS: ShipmentCarrier =
            ShipmentCarrier("NEWZEALAND_COURIERS", Known.NEWZEALAND_COURIERS)

        /** Etomars. */
        @JvmField val ETOMARS: ShipmentCarrier = ShipmentCarrier("ETOMARS", Known.ETOMARS)

        /** VIR Transport. */
        @JvmField
        val VIRTRANSPORT: ShipmentCarrier = ShipmentCarrier("VIRTRANSPORT", Known.VIRTRANSPORT)

        /** Wizmo. */
        @JvmField val WIZMO: ShipmentCarrier = ShipmentCarrier("WIZMO", Known.WIZMO)

        /** Palletways. */
        @JvmField val PALLETWAYS: ShipmentCarrier = ShipmentCarrier("PALLETWAYS", Known.PALLETWAYS)

        /** i-dika. */
        @JvmField val I_DIKA: ShipmentCarrier = ShipmentCarrier("I_DIKA", Known.I_DIKA)

        /** CFL Logistics. */
        @JvmField
        val CFL_LOGISTICS: ShipmentCarrier = ShipmentCarrier("CFL_LOGISTICS", Known.CFL_LOGISTICS)

        /** GEM Worldwide. */
        @JvmField
        val GEMWORLDWIDE: ShipmentCarrier = ShipmentCarrier("GEMWORLDWIDE", Known.GEMWORLDWIDE)

        /** Tai Wan Global Business. */
        @JvmField
        val GLOBAL_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("GLOBAL_EXPRESS", Known.GLOBAL_EXPRESS)

        /** Transgroup courier. */
        @JvmField
        val LOGISTYX_TRANSGROUP: ShipmentCarrier =
            ShipmentCarrier("LOGISTYX_TRANSGROUP", Known.LOGISTYX_TRANSGROUP)

        /** West Bank Courier. */
        @JvmField
        val WESTBANK_COURIER: ShipmentCarrier =
            ShipmentCarrier("WESTBANK_COURIER", Known.WESTBANK_COURIER)

        /** Arco Spedizioni SP. */
        @JvmField
        val ARCO_SPEDIZIONI: ShipmentCarrier =
            ShipmentCarrier("ARCO_SPEDIZIONI", Known.ARCO_SPEDIZIONI)

        /** YDH express. */
        @JvmField
        val YDH_EXPRESS: ShipmentCarrier = ShipmentCarrier("YDH_EXPRESS", Known.YDH_EXPRESS)

        /** Parcelink Logistics. */
        @JvmField
        val PARCELINKLOGISTICS: ShipmentCarrier =
            ShipmentCarrier("PARCELINKLOGISTICS", Known.PARCELINKLOGISTICS)

        /** CND Express. */
        @JvmField val CNDEXPRESS: ShipmentCarrier = ShipmentCarrier("CNDEXPRESS", Known.CNDEXPRESS)

        /** NOX NightTimeExpress. */
        @JvmField
        val NOX_NIGHT_TIME_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("NOX_NIGHT_TIME_EXPRESS", Known.NOX_NIGHT_TIME_EXPRESS)

        /** Aeronet couriers. */
        @JvmField val AERONET: ShipmentCarrier = ShipmentCarrier("AERONET", Known.AERONET)

        /** LTIAN EXP. */
        @JvmField val LTIANEXP: ShipmentCarrier = ShipmentCarrier("LTIANEXP", Known.LTIANEXP)

        /** Integra2. */
        @JvmField
        val INTEGRA2_FTP: ShipmentCarrier = ShipmentCarrier("INTEGRA2_FTP", Known.INTEGRA2_FTP)

        /** PARCEL ONE. */
        @JvmField val PARCELONE: ShipmentCarrier = ShipmentCarrier("PARCELONE", Known.PARCELONE)

        /** Innight Express Germany GmbH (nox NachtExpress). */
        @JvmField
        val NOX_NACHTEXPRESS: ShipmentCarrier =
            ShipmentCarrier("NOX_NACHTEXPRESS", Known.NOX_NACHTEXPRESS)

        /** China Post. */
        @JvmField
        val CN_CHINA_POST_EMS: ShipmentCarrier =
            ShipmentCarrier("CN_CHINA_POST_EMS", Known.CN_CHINA_POST_EMS)

        /** Chukou1. */
        @JvmField val CHUKOU1: ShipmentCarrier = ShipmentCarrier("CHUKOU1", Known.CHUKOU1)

        /** GLS General Logistics Systems Slovakia s.r.o.. */
        @JvmField val GLS_SLOV: ShipmentCarrier = ShipmentCarrier("GLS_SLOV", Known.GLS_SLOV)

        /** OrangeDS (Orange Distribution Solutions Inc). */
        @JvmField val ORANGE_DS: ShipmentCarrier = ShipmentCarrier("ORANGE_DS", Known.ORANGE_DS)

        /** Joom Logistics. */
        @JvmField val JOOM_LOGIS: ShipmentCarrier = ShipmentCarrier("JOOM_LOGIS", Known.JOOM_LOGIS)

        /** StarTrack (startrack.com.au). */
        @JvmField
        val AUS_STARTRACK: ShipmentCarrier = ShipmentCarrier("AUS_STARTRACK", Known.AUS_STARTRACK)

        /** dhl Global. */
        @JvmField val DHL: ShipmentCarrier = ShipmentCarrier("DHL", Known.DHL)

        /** APC postal logistics germany. */
        @JvmField val GB_APC: ShipmentCarrier = ShipmentCarrier("GB_APC", Known.GB_APC)

        /** Bonds Courier Service (bondscouriers.com.au). */
        @JvmField
        val BONDSCOURIERS: ShipmentCarrier = ShipmentCarrier("BONDSCOURIERS", Known.BONDSCOURIERS)

        /** Japan Post. */
        @JvmField
        val JPN_JAPAN_POST: ShipmentCarrier =
            ShipmentCarrier("JPN_JAPAN_POST", Known.JPN_JAPAN_POST)

        /** United States Postal Service. */
        @JvmField val USPS: ShipmentCarrier = ShipmentCarrier("USPS", Known.USPS)

        /** WinIt. */
        @JvmField val WINIT: ShipmentCarrier = ShipmentCarrier("WINIT", Known.WINIT)

        /** OCA Argentina. */
        @JvmField val ARG_OCA: ShipmentCarrier = ShipmentCarrier("ARG_OCA", Known.ARG_OCA)

        /** Taiwan Post. */
        @JvmField
        val TW_TAIWAN_POST: ShipmentCarrier =
            ShipmentCarrier("TW_TAIWAN_POST", Known.TW_TAIWAN_POST)

        /** DMM Network. */
        @JvmField
        val DMM_NETWORK: ShipmentCarrier = ShipmentCarrier("DMM_NETWORK", Known.DMM_NETWORK)

        /** TNT Express. */
        @JvmField val TNT: ShipmentCarrier = ShipmentCarrier("TNT", Known.TNT)

        /** BH Posta (www.posta.ba). */
        @JvmField val BH_POSTA: ShipmentCarrier = ShipmentCarrier("BH_POSTA", Known.BH_POSTA)

        /** Postnord sweden. */
        @JvmField
        val SWE_POSTNORD: ShipmentCarrier = ShipmentCarrier("SWE_POSTNORD", Known.SWE_POSTNORD)

        /** Canada Post. */
        @JvmField
        val CA_CANADA_POST: ShipmentCarrier =
            ShipmentCarrier("CA_CANADA_POST", Known.CA_CANADA_POST)

        /** Wiseloads. */
        @JvmField val WISELOADS: ShipmentCarrier = ShipmentCarrier("WISELOADS", Known.WISELOADS)

        /** Asendia HonKong. */
        @JvmField val ASENDIA_HK: ShipmentCarrier = ShipmentCarrier("ASENDIA_HK", Known.ASENDIA_HK)

        /** GLS Netherland. */
        @JvmField val NLD_GLS: ShipmentCarrier = ShipmentCarrier("NLD_GLS", Known.NLD_GLS)

        /** Redpack. */
        @JvmField
        val MEX_REDPACK: ShipmentCarrier = ShipmentCarrier("MEX_REDPACK", Known.MEX_REDPACK)

        /** Jet-Ship Worldwide. */
        @JvmField val JET_SHIP: ShipmentCarrier = ShipmentCarrier("JET_SHIP", Known.JET_SHIP)

        /** DHL Express. */
        @JvmField
        val DE_DHL_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("DE_DHL_EXPRESS", Known.DE_DHL_EXPRESS)

        /** Ninja van Thai. */
        @JvmField
        val NINJAVAN_THAI: ShipmentCarrier = ShipmentCarrier("NINJAVAN_THAI", Known.NINJAVAN_THAI)

        /** Raben Group. */
        @JvmField
        val RABEN_GROUP: ShipmentCarrier = ShipmentCarrier("RABEN_GROUP", Known.RABEN_GROUP)

        /** ASM(GLS Spain). */
        @JvmField val ESP_ASM: ShipmentCarrier = ShipmentCarrier("ESP_ASM", Known.ESP_ASM)

        /** Hrvatska posta. */
        @JvmField
        val HRV_HRVATSKA: ShipmentCarrier = ShipmentCarrier("HRV_HRVATSKA", Known.HRV_HRVATSKA)

        /** Estes Express Lines. */
        @JvmField
        val GLOBAL_ESTES: ShipmentCarrier = ShipmentCarrier("GLOBAL_ESTES", Known.GLOBAL_ESTES)

        /** Lietuvos pastas. */
        @JvmField
        val LTU_LIETUVOS: ShipmentCarrier = ShipmentCarrier("LTU_LIETUVOS", Known.LTU_LIETUVOS)

        /** DHL Benelux. */
        @JvmField val BEL_DHL: ShipmentCarrier = ShipmentCarrier("BEL_DHL", Known.BEL_DHL)

        /** Australia Post. */
        @JvmField val AU_AU_POST: ShipmentCarrier = ShipmentCarrier("AU_AU_POST", Known.AU_AU_POST)

        /** SPEEDEX couriers. */
        @JvmField
        val SPEEDEXCOURIER: ShipmentCarrier =
            ShipmentCarrier("SPEEDEXCOURIER", Known.SPEEDEXCOURIER)

        /** Colissimo. */
        @JvmField val FR_COLIS: ShipmentCarrier = ShipmentCarrier("FR_COLIS", Known.FR_COLIS)

        /** Aramex. */
        @JvmField val ARAMEX: ShipmentCarrier = ShipmentCarrier("ARAMEX", Known.ARAMEX)

        /** DPEX (www.dpex.com). */
        @JvmField val DPEX: ShipmentCarrier = ShipmentCarrier("DPEX", Known.DPEX)

        /** Airpak Express. */
        @JvmField val MYS_AIRPAK: ShipmentCarrier = ShipmentCarrier("MYS_AIRPAK", Known.MYS_AIRPAK)

        /** Cuckoo Express. */
        @JvmField
        val CUCKOOEXPRESS: ShipmentCarrier = ShipmentCarrier("CUCKOOEXPRESS", Known.CUCKOOEXPRESS)

        /** DPD Poland. */
        @JvmField val DPD_POLAND: ShipmentCarrier = ShipmentCarrier("DPD_POLAND", Known.DPD_POLAND)

        /** PostNL International. */
        @JvmField val NLD_POSTNL: ShipmentCarrier = ShipmentCarrier("NLD_POSTNL", Known.NLD_POSTNL)

        /** Nim Express. */
        @JvmField
        val NIM_EXPRESS: ShipmentCarrier = ShipmentCarrier("NIM_EXPRESS", Known.NIM_EXPRESS)

        /** Quantium. */
        @JvmField val QUANTIUM: ShipmentCarrier = ShipmentCarrier("QUANTIUM", Known.QUANTIUM)

        /** Sendle. */
        @JvmField val SENDLE: ShipmentCarrier = ShipmentCarrier("SENDLE", Known.SENDLE)

        /** Redur Spain. */
        @JvmField val ESP_REDUR: ShipmentCarrier = ShipmentCarrier("ESP_REDUR", Known.ESP_REDUR)

        /** Matkahuolto. */
        @JvmField
        val MATKAHUOLTO: ShipmentCarrier = ShipmentCarrier("MATKAHUOLTO", Known.MATKAHUOLTO)

        /** Cpacket couriers. */
        @JvmField val CPACKET: ShipmentCarrier = ShipmentCarrier("CPACKET", Known.CPACKET)

        /** Posti courier. */
        @JvmField val POSTI: ShipmentCarrier = ShipmentCarrier("POSTI", Known.POSTI)

        /** Hunter Express. */
        @JvmField
        val HUNTER_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("HUNTER_EXPRESS", Known.HUNTER_EXPRESS)

        /** Choir Express Indonesia. */
        @JvmField val CHOIR_EXP: ShipmentCarrier = ShipmentCarrier("CHOIR_EXP", Known.CHOIR_EXP)

        /** Legion Express. */
        @JvmField
        val LEGION_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("LEGION_EXPRESS", Known.LEGION_EXPRESS)

        /** austrian post. */
        @JvmField
        val AUSTRIAN_POST_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("AUSTRIAN_POST_EXPRESS", Known.AUSTRIAN_POST_EXPRESS)

        /** Grupo ampm. */
        @JvmField val GRUPO: ShipmentCarrier = ShipmentCarrier("GRUPO", Known.GRUPO)

        /** Post Roman (www.posta-romana.ro). */
        @JvmField val POSTA_RO: ShipmentCarrier = ShipmentCarrier("POSTA_RO", Known.POSTA_RO)

        /** Interparcel UK. */
        @JvmField
        val INTERPARCEL_UK: ShipmentCarrier =
            ShipmentCarrier("INTERPARCEL_UK", Known.INTERPARCEL_UK)

        /** ABF Freight. */
        @JvmField val GLOBAL_ABF: ShipmentCarrier = ShipmentCarrier("GLOBAL_ABF", Known.GLOBAL_ABF)

        /** Posten Norge (www.posten.no). */
        @JvmField
        val POSTEN_NORGE: ShipmentCarrier = ShipmentCarrier("POSTEN_NORGE", Known.POSTEN_NORGE)

        /** Xpert Delivery. */
        @JvmField
        val XPERT_DELIVERY: ShipmentCarrier =
            ShipmentCarrier("XPERT_DELIVERY", Known.XPERT_DELIVERY)

        /** DHl (Reference number). */
        @JvmField val DHL_REFR: ShipmentCarrier = ShipmentCarrier("DHL_REFR", Known.DHL_REFR)

        /** DHL HonKong. */
        @JvmField val DHL_HK: ShipmentCarrier = ShipmentCarrier("DHL_HK", Known.DHL_HK)

        /** SKYNET UAE. */
        @JvmField val SKYNET_UAE: ShipmentCarrier = ShipmentCarrier("SKYNET_UAE", Known.SKYNET_UAE)

        /** Gojek. */
        @JvmField val GOJEK: ShipmentCarrier = ShipmentCarrier("GOJEK", Known.GOJEK)

        /** Yodel International. */
        @JvmField
        val YODEL_INTNL: ShipmentCarrier = ShipmentCarrier("YODEL_INTNL", Known.YODEL_INTNL)

        /** Janco Ecommerce. */
        @JvmField val JANCO: ShipmentCarrier = ShipmentCarrier("JANCO", Known.JANCO)

        /** YTO Express. */
        @JvmField val YTO: ShipmentCarrier = ShipmentCarrier("YTO", Known.YTO)

        /** Wise Express. */
        @JvmField
        val WISE_EXPRESS: ShipmentCarrier = ShipmentCarrier("WISE_EXPRESS", Known.WISE_EXPRESS)

        /** J&T Express Vietnam. */
        @JvmField
        val JTEXPRESS_VN: ShipmentCarrier = ShipmentCarrier("JTEXPRESS_VN", Known.JTEXPRESS_VN)

        /** FedEx International MailService. */
        @JvmField
        val FEDEX_INTL_MLSERV: ShipmentCarrier =
            ShipmentCarrier("FEDEX_INTL_MLSERV", Known.FEDEX_INTL_MLSERV)

        /** VAMOX. */
        @JvmField val VAMOX: ShipmentCarrier = ShipmentCarrier("VAMOX", Known.VAMOX)

        /** AMS Group. */
        @JvmField val AMS_GRP: ShipmentCarrier = ShipmentCarrier("AMS_GRP", Known.AMS_GRP)

        /** DHL Japan. */
        @JvmField val DHL_JP: ShipmentCarrier = ShipmentCarrier("DHL_JP", Known.DHL_JP)

        /** HR Parcel. */
        @JvmField val HRPARCEL: ShipmentCarrier = ShipmentCarrier("HRPARCEL", Known.HRPARCEL)

        /** GESWL Express. */
        @JvmField val GESWL: ShipmentCarrier = ShipmentCarrier("GESWL", Known.GESWL)

        /** Blue Star. */
        @JvmField val BLUESTAR: ShipmentCarrier = ShipmentCarrier("BLUESTAR", Known.BLUESTAR)

        /** CDEK TR. */
        @JvmField val CDEK_TR: ShipmentCarrier = ShipmentCarrier("CDEK_TR", Known.CDEK_TR)

        /** Innovel courier. */
        @JvmField val DESCARTES: ShipmentCarrier = ShipmentCarrier("DESCARTES", Known.DESCARTES)

        /** Deltec Courier. */
        @JvmField val DELTEC_UK: ShipmentCarrier = ShipmentCarrier("DELTEC_UK", Known.DELTEC_UK)

        /** DTDC express. */
        @JvmField
        val DTDC_EXPRESS: ShipmentCarrier = ShipmentCarrier("DTDC_EXPRESS", Known.DTDC_EXPRESS)

        /** tourline. */
        @JvmField val TOURLINE: ShipmentCarrier = ShipmentCarrier("TOURLINE", Known.TOURLINE)

        /** B&H Worldwide. */
        @JvmField
        val BH_WORLDWIDE: ShipmentCarrier = ShipmentCarrier("BH_WORLDWIDE", Known.BH_WORLDWIDE)

        /** OCS ANA Group. */
        @JvmField val OCS: ShipmentCarrier = ShipmentCarrier("OCS", Known.OCS)

        /** yingnuo logistics. */
        @JvmField
        val YINGNUO_LOGISTICS: ShipmentCarrier =
            ShipmentCarrier("YINGNUO_LOGISTICS", Known.YINGNUO_LOGISTICS)

        /** United Parcel Service. */
        @JvmField val UPS: ShipmentCarrier = ShipmentCarrier("UPS", Known.UPS)

        /** Toll IPEC. */
        @JvmField val TOLL: ShipmentCarrier = ShipmentCarrier("TOLL", Known.TOLL)

        /** SEUR portugal. */
        @JvmField val PRT_SEUR: ShipmentCarrier = ShipmentCarrier("PRT_SEUR", Known.PRT_SEUR)

        /** DTDC Australia. */
        @JvmField val DTDC_AU: ShipmentCarrier = ShipmentCarrier("DTDC_AU", Known.DTDC_AU)

        /** Dynamic Logistics. */
        @JvmField
        val THA_DYNAMIC_LOGISTICS: ShipmentCarrier =
            ShipmentCarrier("THA_DYNAMIC_LOGISTICS", Known.THA_DYNAMIC_LOGISTICS)

        /** UBI Smart Parcel. */
        @JvmField
        val UBI_LOGISTICS: ShipmentCarrier = ShipmentCarrier("UBI_LOGISTICS", Known.UBI_LOGISTICS)

        /** FedEx Cross Border. */
        @JvmField
        val FEDEX_CROSSBORDER: ShipmentCarrier =
            ShipmentCarrier("FEDEX_CROSSBORDER", Known.FEDEX_CROSSBORDER)

        /** A1Post. */
        @JvmField val A1_POST: ShipmentCarrier = ShipmentCarrier("A1POST", Known.A1_POST)

        /** Tazmanian Freight Systems. */
        @JvmField
        val TAZMANIAN_FREIGHT: ShipmentCarrier =
            ShipmentCarrier("TAZMANIAN_FREIGHT", Known.TAZMANIAN_FREIGHT)

        /** CJ International malaysia. */
        @JvmField val CJ_INT_MY: ShipmentCarrier = ShipmentCarrier("CJ_INT_MY", Known.CJ_INT_MY)

        /** Saia LTL Freight. */
        @JvmField
        val SAIA_FREIGHT: ShipmentCarrier = ShipmentCarrier("SAIA_FREIGHT", Known.SAIA_FREIGHT)

        /** Qxpress. */
        @JvmField val SG_QXPRESS: ShipmentCarrier = ShipmentCarrier("SG_QXPRESS", Known.SG_QXPRESS)

        /** Nhans Solutions. */
        @JvmField
        val NHANS_SOLUTIONS: ShipmentCarrier =
            ShipmentCarrier("NHANS_SOLUTIONS", Known.NHANS_SOLUTIONS)

        /** DPD France. */
        @JvmField val DPD_FR: ShipmentCarrier = ShipmentCarrier("DPD_FR", Known.DPD_FR)

        /** Coordinadora. */
        @JvmField
        val COORDINADORA: ShipmentCarrier = ShipmentCarrier("COORDINADORA", Known.COORDINADORA)

        /** Grupo logistico Andreani. */
        @JvmField val ANDREANI: ShipmentCarrier = ShipmentCarrier("ANDREANI", Known.ANDREANI)

        /** Doora Logistics. */
        @JvmField val DOORA: ShipmentCarrier = ShipmentCarrier("DOORA", Known.DOORA)

        /** Interparcel New Zealand. */
        @JvmField
        val INTERPARCEL_NZ: ShipmentCarrier =
            ShipmentCarrier("INTERPARCEL_NZ", Known.INTERPARCEL_NZ)

        /** Jam Express Philippines. */
        @JvmField
        val PHL_JAMEXPRESS: ShipmentCarrier =
            ShipmentCarrier("PHL_JAMEXPRESS", Known.PHL_JAMEXPRESS)

        /** bel_belgium_post. */
        @JvmField
        val BEL_BELGIUM_POST: ShipmentCarrier =
            ShipmentCarrier("BEL_BELGIUM_POST", Known.BEL_BELGIUM_POST)

        /** us_apc. */
        @JvmField val US_APC: ShipmentCarrier = ShipmentCarrier("US_APC", Known.US_APC)

        /** idn_pos. */
        @JvmField val IDN_POS: ShipmentCarrier = ShipmentCarrier("IDN_POS", Known.IDN_POS)

        /** fr_mondial. */
        @JvmField val FR_MONDIAL: ShipmentCarrier = ShipmentCarrier("FR_MONDIAL", Known.FR_MONDIAL)

        /** DE DHL. */
        @JvmField val DE_DHL: ShipmentCarrier = ShipmentCarrier("DE_DHL", Known.DE_DHL)

        /** hk_rpx. */
        @JvmField val HK_RPX: ShipmentCarrier = ShipmentCarrier("HK_RPX", Known.HK_RPX)

        /** dhl_pieceid. */
        @JvmField
        val DHL_PIECEID: ShipmentCarrier = ShipmentCarrier("DHL_PIECEID", Known.DHL_PIECEID)

        /** vnpost_ems. */
        @JvmField val VNPOST_EMS: ShipmentCarrier = ShipmentCarrier("VNPOST_EMS", Known.VNPOST_EMS)

        /** rrdonnelley. */
        @JvmField
        val RRDONNELLEY: ShipmentCarrier = ShipmentCarrier("RRDONNELLEY", Known.RRDONNELLEY)

        /** dpd_de. */
        @JvmField val DPD_DE: ShipmentCarrier = ShipmentCarrier("DPD_DE", Known.DPD_DE)

        /** delcart_in. */
        @JvmField val DELCART_IN: ShipmentCarrier = ShipmentCarrier("DELCART_IN", Known.DELCART_IN)

        /** imexglobalsolutions. */
        @JvmField
        val IMEXGLOBALSOLUTIONS: ShipmentCarrier =
            ShipmentCarrier("IMEXGLOBALSOLUTIONS", Known.IMEXGLOBALSOLUTIONS)

        /** ACOMMERCE. */
        @JvmField val ACOMMERCE: ShipmentCarrier = ShipmentCarrier("ACOMMERCE", Known.ACOMMERCE)

        /** eurodis. */
        @JvmField val EURODIS: ShipmentCarrier = ShipmentCarrier("EURODIS", Known.EURODIS)

        /** CANPAR. */
        @JvmField val CANPAR: ShipmentCarrier = ShipmentCarrier("CANPAR", Known.CANPAR)

        /** GLS. */
        @JvmField val GLS: ShipmentCarrier = ShipmentCarrier("GLS", Known.GLS)

        /** Ecom Express. */
        @JvmField val IND_ECOM: ShipmentCarrier = ShipmentCarrier("IND_ECOM", Known.IND_ECOM)

        /** Envialia. */
        @JvmField
        val ESP_ENVIALIA: ShipmentCarrier = ShipmentCarrier("ESP_ENVIALIA", Known.ESP_ENVIALIA)

        /** dhl UK. */
        @JvmField val DHL_UK: ShipmentCarrier = ShipmentCarrier("DHL_UK", Known.DHL_UK)

        /** SMSA Express. */
        @JvmField
        val SMSA_EXPRESS: ShipmentCarrier = ShipmentCarrier("SMSA_EXPRESS", Known.SMSA_EXPRESS)

        /** TNT France. */
        @JvmField val TNT_FR: ShipmentCarrier = ShipmentCarrier("TNT_FR", Known.TNT_FR)

        /** DEX-I courier. */
        @JvmField val DEX_I: ShipmentCarrier = ShipmentCarrier("DEX_I", Known.DEX_I)

        /** Budbee courier. */
        @JvmField
        val BUDBEE_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("BUDBEE_WEBHOOK", Known.BUDBEE_WEBHOOK)

        /** Copa Airlines Courier. */
        @JvmField
        val COPA_COURIER: ShipmentCarrier = ShipmentCarrier("COPA_COURIER", Known.COPA_COURIER)

        /** Vietnam Post. */
        @JvmField
        val VNM_VIETNAM_POST: ShipmentCarrier =
            ShipmentCarrier("VNM_VIETNAM_POST", Known.VNM_VIETNAM_POST)

        /** DPD HongKong. */
        @JvmField val DPD_HK: ShipmentCarrier = ShipmentCarrier("DPD_HK", Known.DPD_HK)

        /** Toll New Zealand. */
        @JvmField val TOLL_NZ: ShipmentCarrier = ShipmentCarrier("TOLL_NZ", Known.TOLL_NZ)

        /** Echo courier. */
        @JvmField val ECHO: ShipmentCarrier = ShipmentCarrier("ECHO", Known.ECHO)

        /** FedEx® Freight. */
        @JvmField val FEDEX_FR: ShipmentCarrier = ShipmentCarrier("FEDEX_FR", Known.FEDEX_FR)

        /** Border Express. */
        @JvmField
        val BORDEREXPRESS: ShipmentCarrier = ShipmentCarrier("BORDEREXPRESS", Known.BORDEREXPRESS)

        /** MailPlus (Japan). */
        @JvmField
        val MAILPLUS_JPN: ShipmentCarrier = ShipmentCarrier("MAILPLUS_JPN", Known.MAILPLUS_JPN)

        /** TNT UK Reference. */
        @JvmField
        val TNT_UK_REFR: ShipmentCarrier = ShipmentCarrier("TNT_UK_REFR", Known.TNT_UK_REFR)

        /** KEC courier. */
        @JvmField val KEC: ShipmentCarrier = ShipmentCarrier("KEC", Known.KEC)

        /** DPD Romania. */
        @JvmField val DPD_RO: ShipmentCarrier = ShipmentCarrier("DPD_RO", Known.DPD_RO)

        /** TNT_JP. */
        @JvmField val TNT_JP: ShipmentCarrier = ShipmentCarrier("TNT_JP", Known.TNT_JP)

        /** TH_CJ. */
        @JvmField val TH_CJ: ShipmentCarrier = ShipmentCarrier("TH_CJ", Known.TH_CJ)

        /** EC_CN. */
        @JvmField val EC_CN: ShipmentCarrier = ShipmentCarrier("EC_CN", Known.EC_CN)

        /** FASTWAY_UK. */
        @JvmField val FASTWAY_UK: ShipmentCarrier = ShipmentCarrier("FASTWAY_UK", Known.FASTWAY_UK)

        /** FASTWAY_US. */
        @JvmField val FASTWAY_US: ShipmentCarrier = ShipmentCarrier("FASTWAY_US", Known.FASTWAY_US)

        /** GLS_DE. */
        @JvmField val GLS_DE: ShipmentCarrier = ShipmentCarrier("GLS_DE", Known.GLS_DE)

        /** GLS_ES. */
        @JvmField val GLS_ES: ShipmentCarrier = ShipmentCarrier("GLS_ES", Known.GLS_ES)

        /** GLS_FR. */
        @JvmField val GLS_FR: ShipmentCarrier = ShipmentCarrier("GLS_FR", Known.GLS_FR)

        /** MONDIAL_BE. */
        @JvmField val MONDIAL_BE: ShipmentCarrier = ShipmentCarrier("MONDIAL_BE", Known.MONDIAL_BE)

        /** SGT_IT. */
        @JvmField val SGT_IT: ShipmentCarrier = ShipmentCarrier("SGT_IT", Known.SGT_IT)

        /** TNT_CN. */
        @JvmField val TNT_CN: ShipmentCarrier = ShipmentCarrier("TNT_CN", Known.TNT_CN)

        /** TNT_DE. */
        @JvmField val TNT_DE: ShipmentCarrier = ShipmentCarrier("TNT_DE", Known.TNT_DE)

        /** TNT_ES. */
        @JvmField val TNT_ES: ShipmentCarrier = ShipmentCarrier("TNT_ES", Known.TNT_ES)

        /** TNT_PL. */
        @JvmField val TNT_PL: ShipmentCarrier = ShipmentCarrier("TNT_PL", Known.TNT_PL)

        /** PARCELFORCE. */
        @JvmField
        val PARCELFORCE: ShipmentCarrier = ShipmentCarrier("PARCELFORCE", Known.PARCELFORCE)

        /** SWISS POST. */
        @JvmField val SWISS_POST: ShipmentCarrier = ShipmentCarrier("SWISS_POST", Known.SWISS_POST)

        /** TOLL IPEC. */
        @JvmField val TOLL_IPEC: ShipmentCarrier = ShipmentCarrier("TOLL_IPEC", Known.TOLL_IPEC)

        /** AIR 21. */
        @JvmField val AIR_21: ShipmentCarrier = ShipmentCarrier("AIR_21", Known.AIR_21)

        /** AIRSPEED. */
        @JvmField val AIRSPEED: ShipmentCarrier = ShipmentCarrier("AIRSPEED", Known.AIRSPEED)

        /** BERT. */
        @JvmField val BERT: ShipmentCarrier = ShipmentCarrier("BERT", Known.BERT)

        /** BLUEDART. */
        @JvmField val BLUEDART: ShipmentCarrier = ShipmentCarrier("BLUEDART", Known.BLUEDART)

        /** COLLECTPLUS. */
        @JvmField
        val COLLECTPLUS: ShipmentCarrier = ShipmentCarrier("COLLECTPLUS", Known.COLLECTPLUS)

        /** COURIERPLUS. */
        @JvmField
        val COURIERPLUS: ShipmentCarrier = ShipmentCarrier("COURIERPLUS", Known.COURIERPLUS)

        /** COURIER POST. */
        @JvmField
        val COURIER_POST: ShipmentCarrier = ShipmentCarrier("COURIER_POST", Known.COURIER_POST)

        /** dhl_global_mail. */
        @JvmField
        val DHL_GLOBAL_MAIL: ShipmentCarrier =
            ShipmentCarrier("DHL_GLOBAL_MAIL", Known.DHL_GLOBAL_MAIL)

        /** dpd_uk. */
        @JvmField val DPD_UK: ShipmentCarrier = ShipmentCarrier("DPD_UK", Known.DPD_UK)

        /** DELTEC DE. */
        @JvmField val DELTEC_DE: ShipmentCarrier = ShipmentCarrier("DELTEC_DE", Known.DELTEC_DE)

        /** deutsche_de. */
        @JvmField
        val DEUTSCHE_DE: ShipmentCarrier = ShipmentCarrier("DEUTSCHE_DE", Known.DEUTSCHE_DE)

        /** DOTZOT. */
        @JvmField val DOTZOT: ShipmentCarrier = ShipmentCarrier("DOTZOT", Known.DOTZOT)

        /** elta_gr. */
        @JvmField val ELTA_GR: ShipmentCarrier = ShipmentCarrier("ELTA_GR", Known.ELTA_GR)

        /** ems_cn. */
        @JvmField val EMS_CN: ShipmentCarrier = ShipmentCarrier("EMS_CN", Known.EMS_CN)

        /** ECARGO. */
        @JvmField val ECARGO: ShipmentCarrier = ShipmentCarrier("ECARGO", Known.ECARGO)

        /** ENSENDA. */
        @JvmField val ENSENDA: ShipmentCarrier = ShipmentCarrier("ENSENDA", Known.ENSENDA)

        /** fercam_it. */
        @JvmField val FERCAM_IT: ShipmentCarrier = ShipmentCarrier("FERCAM_IT", Known.FERCAM_IT)

        /** fastway_za. */
        @JvmField val FASTWAY_ZA: ShipmentCarrier = ShipmentCarrier("FASTWAY_ZA", Known.FASTWAY_ZA)

        /** fastway_au. */
        @JvmField val FASTWAY_AU: ShipmentCarrier = ShipmentCarrier("FASTWAY_AU", Known.FASTWAY_AU)

        /** first_logisitcs. */
        @JvmField
        val FIRST_LOGISITCS: ShipmentCarrier =
            ShipmentCarrier("FIRST_LOGISITCS", Known.FIRST_LOGISITCS)

        /** GEODIS. */
        @JvmField val GEODIS: ShipmentCarrier = ShipmentCarrier("GEODIS", Known.GEODIS)

        /** GLOBEGISTICS. */
        @JvmField
        val GLOBEGISTICS: ShipmentCarrier = ShipmentCarrier("GLOBEGISTICS", Known.GLOBEGISTICS)

        /** GREYHOUND. */
        @JvmField val GREYHOUND: ShipmentCarrier = ShipmentCarrier("GREYHOUND", Known.GREYHOUND)

        /** jetship_my. */
        @JvmField val JETSHIP_MY: ShipmentCarrier = ShipmentCarrier("JETSHIP_MY", Known.JETSHIP_MY)

        /** LION PARCEL. */
        @JvmField
        val LION_PARCEL: ShipmentCarrier = ShipmentCarrier("LION_PARCEL", Known.LION_PARCEL)

        /** AEROFLASH. */
        @JvmField val AEROFLASH: ShipmentCarrier = ShipmentCarrier("AEROFLASH", Known.AEROFLASH)

        /** ONTRAC. */
        @JvmField val ONTRAC: ShipmentCarrier = ShipmentCarrier("ONTRAC", Known.ONTRAC)

        /** SAGAWA. */
        @JvmField val SAGAWA: ShipmentCarrier = ShipmentCarrier("SAGAWA", Known.SAGAWA)

        /** SIODEMKA. */
        @JvmField val SIODEMKA: ShipmentCarrier = ShipmentCarrier("SIODEMKA", Known.SIODEMKA)

        /** startrack. */
        @JvmField val STARTRACK: ShipmentCarrier = ShipmentCarrier("STARTRACK", Known.STARTRACK)

        /** tnt_au. */
        @JvmField val TNT_AU: ShipmentCarrier = ShipmentCarrier("TNT_AU", Known.TNT_AU)

        /** tnt_it. */
        @JvmField val TNT_IT: ShipmentCarrier = ShipmentCarrier("TNT_IT", Known.TNT_IT)

        /** TRANSMISSION. */
        @JvmField
        val TRANSMISSION: ShipmentCarrier = ShipmentCarrier("TRANSMISSION", Known.TRANSMISSION)

        /** YAMATO. */
        @JvmField val YAMATO: ShipmentCarrier = ShipmentCarrier("YAMATO", Known.YAMATO)

        /** dhl_it. */
        @JvmField val DHL_IT: ShipmentCarrier = ShipmentCarrier("DHL_IT", Known.DHL_IT)

        /** dhl_at. */
        @JvmField val DHL_AT: ShipmentCarrier = ShipmentCarrier("DHL_AT", Known.DHL_AT)

        /** LOGISTICSWORLDWIDE KR. */
        @JvmField
        val LOGISTICSWORLDWIDE_KR: ShipmentCarrier =
            ShipmentCarrier("LOGISTICSWORLDWIDE_KR", Known.LOGISTICSWORLDWIDE_KR)

        /** gls_spain. */
        @JvmField val GLS_SPAIN: ShipmentCarrier = ShipmentCarrier("GLS_SPAIN", Known.GLS_SPAIN)

        /** amazon_uk_api. */
        @JvmField
        val AMAZON_UK_API: ShipmentCarrier = ShipmentCarrier("AMAZON_UK_API", Known.AMAZON_UK_API)

        /** dpd_fr_reference. */
        @JvmField
        val DPD_FR_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("DPD_FR_REFERENCE", Known.DPD_FR_REFERENCE)

        /** dhlparcel_uk. */
        @JvmField
        val DHLPARCEL_UK: ShipmentCarrier = ShipmentCarrier("DHLPARCEL_UK", Known.DHLPARCEL_UK)

        /** megasave. */
        @JvmField val MEGASAVE: ShipmentCarrier = ShipmentCarrier("MEGASAVE", Known.MEGASAVE)

        /** qualitypost. */
        @JvmField
        val QUALITYPOST: ShipmentCarrier = ShipmentCarrier("QUALITYPOST", Known.QUALITYPOST)

        /** ids_logistics. */
        @JvmField
        val IDS_LOGISTICS: ShipmentCarrier = ShipmentCarrier("IDS_LOGISTICS", Known.IDS_LOGISTICS)

        /** joyingbox. */
        @JvmField val JOYINGBOX: ShipmentCarrier = ShipmentCarrier("JOYINGBOX", Known.JOYINGBOX)

        /** panther_order_number. */
        @JvmField
        val PANTHER_ORDER_NUMBER: ShipmentCarrier =
            ShipmentCarrier("PANTHER_ORDER_NUMBER", Known.PANTHER_ORDER_NUMBER)

        /** watkins_shepard. */
        @JvmField
        val WATKINS_SHEPARD: ShipmentCarrier =
            ShipmentCarrier("WATKINS_SHEPARD", Known.WATKINS_SHEPARD)

        /** fasttrack. */
        @JvmField val FASTTRACK: ShipmentCarrier = ShipmentCarrier("FASTTRACK", Known.FASTTRACK)

        /** up_express. */
        @JvmField val UP_EXPRESS: ShipmentCarrier = ShipmentCarrier("UP_EXPRESS", Known.UP_EXPRESS)

        /** elogistica. */
        @JvmField val ELOGISTICA: ShipmentCarrier = ShipmentCarrier("ELOGISTICA", Known.ELOGISTICA)

        /** ecourier. */
        @JvmField val ECOURIER: ShipmentCarrier = ShipmentCarrier("ECOURIER", Known.ECOURIER)

        /** cj_philippines. */
        @JvmField
        val CJ_PHILIPPINES: ShipmentCarrier =
            ShipmentCarrier("CJ_PHILIPPINES", Known.CJ_PHILIPPINES)

        /** speedex. */
        @JvmField val SPEEDEX: ShipmentCarrier = ShipmentCarrier("SPEEDEX", Known.SPEEDEX)

        /** orangeconnex. */
        @JvmField
        val ORANGECONNEX: ShipmentCarrier = ShipmentCarrier("ORANGECONNEX", Known.ORANGECONNEX)

        /** tecor. */
        @JvmField val TECOR: ShipmentCarrier = ShipmentCarrier("TECOR", Known.TECOR)

        /** saee. */
        @JvmField val SAEE: ShipmentCarrier = ShipmentCarrier("SAEE", Known.SAEE)

        /** gls_italy_ftp. */
        @JvmField
        val GLS_ITALY_FTP: ShipmentCarrier = ShipmentCarrier("GLS_ITALY_FTP", Known.GLS_ITALY_FTP)

        /** delivere. */
        @JvmField val DELIVERE: ShipmentCarrier = ShipmentCarrier("DELIVERE", Known.DELIVERE)

        /** yycom. */
        @JvmField val YYCOM: ShipmentCarrier = ShipmentCarrier("YYCOM", Known.YYCOM)

        /** Adicional Logistics. */
        @JvmField
        val ADICIONAL_PT: ShipmentCarrier = ShipmentCarrier("ADICIONAL_PT", Known.ADICIONAL_PT)

        /** DKSH. */
        @JvmField val DKSH: ShipmentCarrier = ShipmentCarrier("DKSH", Known.DKSH)

        /** Nippon Express. */
        @JvmField
        val NIPPON_EXPRESS_FTP: ShipmentCarrier =
            ShipmentCarrier("NIPPON_EXPRESS_FTP", Known.NIPPON_EXPRESS_FTP)

        /** GO Logistics & Storage. */
        @JvmField val GOLS: ShipmentCarrier = ShipmentCarrier("GOLS", Known.GOLS)

        /** FUJIE EXPRESS. */
        @JvmField val FUJEXP: ShipmentCarrier = ShipmentCarrier("FUJEXP", Known.FUJEXP)

        /** QTrack. */
        @JvmField val QTRACK: ShipmentCarrier = ShipmentCarrier("QTRACK", Known.QTRACK)

        /** OM LOGISTICS LTD. */
        @JvmField
        val OMLOGISTICS_API: ShipmentCarrier =
            ShipmentCarrier("OMLOGISTICS_API", Known.OMLOGISTICS_API)

        /** GDPharm Logistics. */
        @JvmField val GDPHARM: ShipmentCarrier = ShipmentCarrier("GDPHARM", Known.GDPHARM)

        /** MISUMI Group Inc.. */
        @JvmField val MISUMI_CN: ShipmentCarrier = ShipmentCarrier("MISUMI_CN", Known.MISUMI_CN)

        /** Rivo. */
        @JvmField val AIR_CANADA: ShipmentCarrier = ShipmentCarrier("AIR_CANADA", Known.AIR_CANADA)

        /** City Express. */
        @JvmField
        val CITY56_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("CITY56_WEBHOOK", Known.CITY56_WEBHOOK)

        /** Sagawa. */
        @JvmField val SAGAWA_API: ShipmentCarrier = ShipmentCarrier("SAGAWA_API", Known.SAGAWA_API)

        /** KedaEX. */
        @JvmField val KEDAEX: ShipmentCarrier = ShipmentCarrier("KEDAEX", Known.KEDAEX)

        /** Pgeon. */
        @JvmField val PGEON_API: ShipmentCarrier = ShipmentCarrier("PGEON_API", Known.PGEON_API)

        /** We World Express. */
        @JvmField
        val WEWORLDEXPRESS: ShipmentCarrier =
            ShipmentCarrier("WEWORLDEXPRESS", Known.WEWORLDEXPRESS)

        /** J&T International logistics. */
        @JvmField
        val JT_LOGISTICS: ShipmentCarrier = ShipmentCarrier("JT_LOGISTICS", Known.JT_LOGISTICS)

        /** Trusk France. */
        @JvmField val TRUSK: ShipmentCarrier = ShipmentCarrier("TRUSK", Known.TRUSK)

        /** ViaXpress. */
        @JvmField val VIAXPRESS: ShipmentCarrier = ShipmentCarrier("VIAXPRESS", Known.VIAXPRESS)

        /** DHL Supply Chain Indonesia. */
        @JvmField
        val DHL_SUPPLYCHAIN_ID: ShipmentCarrier =
            ShipmentCarrier("DHL_SUPPLYCHAIN_ID", Known.DHL_SUPPLYCHAIN_ID)

        /** Zuellig Pharma Korea. */
        @JvmField
        val ZUELLIGPHARMA_SFTP: ShipmentCarrier =
            ShipmentCarrier("ZUELLIGPHARMA_SFTP", Known.ZUELLIGPHARMA_SFTP)

        /** Meest. */
        @JvmField val MEEST: ShipmentCarrier = ShipmentCarrier("MEEST", Known.MEEST)

        /** Toll Priority. */
        @JvmField
        val TOLL_PRIORITY: ShipmentCarrier = ShipmentCarrier("TOLL_PRIORITY", Known.TOLL_PRIORITY)

        /** Mothership. */
        @JvmField
        val MOTHERSHIP_API: ShipmentCarrier =
            ShipmentCarrier("MOTHERSHIP_API", Known.MOTHERSHIP_API)

        /** Capital Transport. */
        @JvmField val CAPITAL: ShipmentCarrier = ShipmentCarrier("CAPITAL", Known.CAPITAL)

        /** Europacket+. */
        @JvmField
        val EUROPAKET_API: ShipmentCarrier = ShipmentCarrier("EUROPAKET_API", Known.EUROPAKET_API)

        /** HFD. */
        @JvmField val HFD: ShipmentCarrier = ShipmentCarrier("HFD", Known.HFD)

        /** Tourline Express. */
        @JvmField
        val TOURLINE_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("TOURLINE_REFERENCE", Known.TOURLINE_REFERENCE)

        /** GIO Express Inc. */
        @JvmField
        val GIO_ECOURIER: ShipmentCarrier = ShipmentCarrier("GIO_ECOURIER", Known.GIO_ECOURIER)

        /** CN Logistics. */
        @JvmField
        val CN_LOGISTICS: ShipmentCarrier = ShipmentCarrier("CN_LOGISTICS", Known.CN_LOGISTICS)

        /** Pandion. */
        @JvmField val PANDION: ShipmentCarrier = ShipmentCarrier("PANDION", Known.PANDION)

        /** Bpost API. */
        @JvmField val BPOST_API: ShipmentCarrier = ShipmentCarrier("BPOST_API", Known.BPOST_API)

        /** Passport Shipping. */
        @JvmField
        val PASSPORTSHIPPING: ShipmentCarrier =
            ShipmentCarrier("PASSPORTSHIPPING", Known.PASSPORTSHIPPING)

        /** Pakajo World. */
        @JvmField val PAKAJO: ShipmentCarrier = ShipmentCarrier("PAKAJO", Known.PAKAJO)

        /** DACHSER. */
        @JvmField val DACHSER: ShipmentCarrier = ShipmentCarrier("DACHSER", Known.DACHSER)

        /** Yusen Logistics. */
        @JvmField val YUSEN_SFTP: ShipmentCarrier = ShipmentCarrier("YUSEN_SFTP", Known.YUSEN_SFTP)

        /** Shypmax. */
        @JvmField val SHYPLITE: ShipmentCarrier = ShipmentCarrier("SHYPLITE", Known.SHYPLITE)

        /** Xingyunyi Logistics. */
        @JvmField val XYY: ShipmentCarrier = ShipmentCarrier("XYY", Known.XYY)

        /** Metropolitan Warehouse & Delivery. */
        @JvmField val MWD: ShipmentCarrier = ShipmentCarrier("MWD", Known.MWD)

        /** Faxe Cargo. */
        @JvmField val FAXECARGO: ShipmentCarrier = ShipmentCarrier("FAXECARGO", Known.FAXECARGO)

        /** Groupe Mazet. */
        @JvmField val MAZET: ShipmentCarrier = ShipmentCarrier("MAZET", Known.MAZET)

        /** First Logistics. */
        @JvmField
        val FIRST_LOGISTICS_API: ShipmentCarrier =
            ShipmentCarrier("FIRST_LOGISTICS_API", Known.FIRST_LOGISTICS_API)

        /** SPRINT PACK. */
        @JvmField
        val SPRINT_PACK: ShipmentCarrier = ShipmentCarrier("SPRINT_PACK", Known.SPRINT_PACK)

        /** Hermes Germany. */
        @JvmField
        val HERMES_DE_FTP: ShipmentCarrier = ShipmentCarrier("HERMES_DE_FTP", Known.HERMES_DE_FTP)

        /** Concise. */
        @JvmField val CONCISE: ShipmentCarrier = ShipmentCarrier("CONCISE", Known.CONCISE)

        /** Kerry Express TaiWan. */
        @JvmField
        val KERRY_EXPRESS_TW_API: ShipmentCarrier =
            ShipmentCarrier("KERRY_EXPRESS_TW_API", Known.KERRY_EXPRESS_TW_API)

        /** EWE Global Express. */
        @JvmField val EWE: ShipmentCarrier = ShipmentCarrier("EWE", Known.EWE)

        /** Fast Despatch Logistics Limited. */
        @JvmField
        val FASTDESPATCH: ShipmentCarrier = ShipmentCarrier("FASTDESPATCH", Known.FASTDESPATCH)

        /** AB Custom Group. */
        @JvmField
        val ABCUSTOM_SFTP: ShipmentCarrier = ShipmentCarrier("ABCUSTOM_SFTP", Known.ABCUSTOM_SFTP)

        /** Chazki. */
        @JvmField val CHAZKI: ShipmentCarrier = ShipmentCarrier("CHAZKI", Known.CHAZKI)

        /** Shippie. */
        @JvmField val SHIPPIE: ShipmentCarrier = ShipmentCarrier("SHIPPIE", Known.SHIPPIE)

        /** GEODIS - Distribution & Express. */
        @JvmField val GEODIS_API: ShipmentCarrier = ShipmentCarrier("GEODIS_API", Known.GEODIS_API)

        /** Naqel Express. */
        @JvmField
        val NAQEL_EXPRESS: ShipmentCarrier = ShipmentCarrier("NAQEL_EXPRESS", Known.NAQEL_EXPRESS)

        /** Papa. */
        @JvmField
        val PAPA_WEBHOOK: ShipmentCarrier = ShipmentCarrier("PAPA_WEBHOOK", Known.PAPA_WEBHOOK)

        /** Forward Air. */
        @JvmField val FORWARDAIR: ShipmentCarrier = ShipmentCarrier("FORWARDAIR", Known.FORWARDAIR)

        /** Dialogo Logistica. */
        @JvmField
        val DIALOGO_LOGISTICA_API: ShipmentCarrier =
            ShipmentCarrier("DIALOGO_LOGISTICA_API", Known.DIALOGO_LOGISTICA_API)

        /** Lalamove. */
        @JvmField
        val LALAMOVE_API: ShipmentCarrier = ShipmentCarrier("LALAMOVE_API", Known.LALAMOVE_API)

        /** Tomydoor. */
        @JvmField val TOMYDOOR: ShipmentCarrier = ShipmentCarrier("TOMYDOOR", Known.TOMYDOOR)

        /** Kronos Express. */
        @JvmField
        val KRONOS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("KRONOS_WEBHOOK", Known.KRONOS_WEBHOOK)

        /** J&T CARGO. */
        @JvmField val JTCARGO: ShipmentCarrier = ShipmentCarrier("JTCARGO", Known.JTCARGO)

        /** T-cat. */
        @JvmField val T_CAT: ShipmentCarrier = ShipmentCarrier("T_CAT", Known.T_CAT)

        /** Concise. */
        @JvmField
        val CONCISE_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("CONCISE_WEBHOOK", Known.CONCISE_WEBHOOK)

        /** Teleport. */
        @JvmField
        val TELEPORT_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("TELEPORT_WEBHOOK", Known.TELEPORT_WEBHOOK)

        /** The Custom Companies. */
        @JvmField
        val CUSTOMCO_API: ShipmentCarrier = ShipmentCarrier("CUSTOMCO_API", Known.CUSTOMCO_API)

        /** Shopee Xpress. */
        @JvmField val SPX_TH: ShipmentCarrier = ShipmentCarrier("SPX_TH", Known.SPX_TH)

        /** Bollore Logistics. */
        @JvmField
        val BOLLORE_LOGISTICS: ShipmentCarrier =
            ShipmentCarrier("BOLLORE_LOGISTICS", Known.BOLLORE_LOGISTICS)

        /** ClickLink. */
        @JvmField
        val CLICKLINK_SFTP: ShipmentCarrier =
            ShipmentCarrier("CLICKLINK_SFTP", Known.CLICKLINK_SFTP)

        /** M3 Logistics. */
        @JvmField
        val M3_LOGISTICS: ShipmentCarrier = ShipmentCarrier("M3LOGISTICS", Known.M3_LOGISTICS)

        /** Vietnam Post. */
        @JvmField val VNPOST_API: ShipmentCarrier = ShipmentCarrier("VNPOST_API", Known.VNPOST_API)

        /** Axlehire. */
        @JvmField
        val AXLEHIRE_FTP: ShipmentCarrier = ShipmentCarrier("AXLEHIRE_FTP", Known.AXLEHIRE_FTP)

        /** Shadowfax. */
        @JvmField val SHADOWFAX: ShipmentCarrier = ShipmentCarrier("SHADOWFAX", Known.SHADOWFAX)

        /** EVRi. */
        @JvmField
        val MYHERMES_UK_API: ShipmentCarrier =
            ShipmentCarrier("MYHERMES_UK_API", Known.MYHERMES_UK_API)

        /** Daiichi Freight System Inc. */
        @JvmField val DAIICHI: ShipmentCarrier = ShipmentCarrier("DAIICHI", Known.DAIICHI)

        /** Mensajeros Urbanos. */
        @JvmField
        val MENSAJEROSURBANOS_API: ShipmentCarrier =
            ShipmentCarrier("MENSAJEROSURBANOS_API", Known.MENSAJEROSURBANOS_API)

        /** PolarSpeed Inc. */
        @JvmField val POLARSPEED: ShipmentCarrier = ShipmentCarrier("POLARSPEED", Known.POLARSPEED)

        /** iDexpress Indonesia. */
        @JvmField
        val IDEXPRESS_ID: ShipmentCarrier = ShipmentCarrier("IDEXPRESS_ID", Known.IDEXPRESS_ID)

        /** Payo. */
        @JvmField val PAYO: ShipmentCarrier = ShipmentCarrier("PAYO", Known.PAYO)

        /** Whistl. */
        @JvmField
        val WHISTL_SFTP: ShipmentCarrier = ShipmentCarrier("WHISTL_SFTP", Known.WHISTL_SFTP)

        /** INTEX Paketdienst GmbH. */
        @JvmField val INTEX_DE: ShipmentCarrier = ShipmentCarrier("INTEX_DE", Known.INTEX_DE)

        /** Trans2u. */
        @JvmField val TRANS2_U: ShipmentCarrier = ShipmentCarrier("TRANS2U", Known.TRANS2_U)

        /** Product Care Services Limited. */
        @JvmField
        val PRODUCTCAREGROUP_SFTP: ShipmentCarrier =
            ShipmentCarrier("PRODUCTCAREGROUP_SFTP", Known.PRODUCTCAREGROUP_SFTP)

        /** Big Smart. */
        @JvmField val BIGSMART: ShipmentCarrier = ShipmentCarrier("BIGSMART", Known.BIGSMART)

        /** Expeditors API Reference. */
        @JvmField
        val EXPEDITORS_API_REF: ShipmentCarrier =
            ShipmentCarrier("EXPEDITORS_API_REF", Known.EXPEDITORS_API_REF)

        /** AIT. */
        @JvmField
        val AITWORLDWIDE_API: ShipmentCarrier =
            ShipmentCarrier("AITWORLDWIDE_API", Known.AITWORLDWIDE_API)

        /** World Courier. */
        @JvmField
        val WORLDCOURIER: ShipmentCarrier = ShipmentCarrier("WORLDCOURIER", Known.WORLDCOURIER)

        /** Quiqup. */
        @JvmField val QUIQUP: ShipmentCarrier = ShipmentCarrier("QUIQUP", Known.QUIQUP)

        /** Agediss. */
        @JvmField
        val AGEDISS_SFTP: ShipmentCarrier = ShipmentCarrier("AGEDISS_SFTP", Known.AGEDISS_SFTP)

        /** Andreani. */
        @JvmField
        val ANDREANI_API: ShipmentCarrier = ShipmentCarrier("ANDREANI_API", Known.ANDREANI_API)

        /** CRL Express. */
        @JvmField val CRLEXPRESS: ShipmentCarrier = ShipmentCarrier("CRLEXPRESS", Known.CRLEXPRESS)

        /** SMARTCAT. */
        @JvmField val SMARTCAT: ShipmentCarrier = ShipmentCarrier("SMARTCAT", Known.SMARTCAT)

        /** Crossflight Limited. */
        @JvmField
        val CROSSFLIGHT: ShipmentCarrier = ShipmentCarrier("CROSSFLIGHT", Known.CROSSFLIGHT)

        /** Pro Carrier. */
        @JvmField val PROCARRIER: ShipmentCarrier = ShipmentCarrier("PROCARRIER", Known.PROCARRIER)

        /** DHL (Reference number). */
        @JvmField
        val DHL_REFERENCE_API: ShipmentCarrier =
            ShipmentCarrier("DHL_REFERENCE_API", Known.DHL_REFERENCE_API)

        /** Seino. */
        @JvmField val SEINO_API: ShipmentCarrier = ShipmentCarrier("SEINO_API", Known.SEINO_API)

        /** WSP Express. */
        @JvmField val WSPEXPRESS: ShipmentCarrier = ShipmentCarrier("WSPEXPRESS", Known.WSPEXPRESS)

        /** Kronos Express. */
        @JvmField val KRONOS: ShipmentCarrier = ShipmentCarrier("KRONOS", Known.KRONOS)

        /** Total Express. */
        @JvmField
        val TOTAL_EXPRESS_API: ShipmentCarrier =
            ShipmentCarrier("TOTAL_EXPRESS_API", Known.TOTAL_EXPRESS_API)

        /** PARCLL. */
        @JvmField val PARCLL: ShipmentCarrier = ShipmentCarrier("PARCLL", Known.PARCLL)

        /** Xpedigo. */
        @JvmField val XPEDIGO: ShipmentCarrier = ShipmentCarrier("XPEDIGO", Known.XPEDIGO)

        /** StarTrack. */
        @JvmField
        val STAR_TRACK_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("STAR_TRACK_WEBHOOK", Known.STAR_TRACK_WEBHOOK)

        /** Georgian Post. */
        @JvmField val GPOST: ShipmentCarrier = ShipmentCarrier("GPOST", Known.GPOST)

        /** UCS. */
        @JvmField val UCS: ShipmentCarrier = ShipmentCarrier("UCS", Known.UCS)

        /** DMF. */
        @JvmField val DMFGROUP: ShipmentCarrier = ShipmentCarrier("DMFGROUP", Known.DMFGROUP)

        /** Coordinadora. */
        @JvmField
        val COORDINADORA_API: ShipmentCarrier =
            ShipmentCarrier("COORDINADORA_API", Known.COORDINADORA_API)

        /** Marken. */
        @JvmField val MARKEN: ShipmentCarrier = ShipmentCarrier("MARKEN", Known.MARKEN)

        /** NTL logistics. */
        @JvmField val NTL: ShipmentCarrier = ShipmentCarrier("NTL", Known.NTL)

        /** Red je Pakketje. */
        @JvmField
        val REDJEPAKKETJE: ShipmentCarrier = ShipmentCarrier("REDJEPAKKETJE", Known.REDJEPAKKETJE)

        /** Allied Express (FTP). */
        @JvmField
        val ALLIED_EXPRESS_FTP: ShipmentCarrier =
            ShipmentCarrier("ALLIED_EXPRESS_FTP", Known.ALLIED_EXPRESS_FTP)

        /** Mondial Relay Spain(Punto Pack). */
        @JvmField
        val MONDIALRELAY_ES: ShipmentCarrier =
            ShipmentCarrier("MONDIALRELAY_ES", Known.MONDIALRELAY_ES)

        /** Naeko Logistics. */
        @JvmField val NAEKO_FTP: ShipmentCarrier = ShipmentCarrier("NAEKO_FTP", Known.NAEKO_FTP)

        /** Mhi. */
        @JvmField val MHI: ShipmentCarrier = ShipmentCarrier("MHI", Known.MHI)

        /** Shippify, Inc. */
        @JvmField val SHIPPIFY: ShipmentCarrier = ShipmentCarrier("SHIPPIFY", Known.SHIPPIFY)

        /** Malca Amit. */
        @JvmField
        val MALCA_AMIT_API: ShipmentCarrier =
            ShipmentCarrier("MALCA_AMIT_API", Known.MALCA_AMIT_API)

        /** J&T Express Singapore. */
        @JvmField
        val JTEXPRESS_SG_API: ShipmentCarrier =
            ShipmentCarrier("JTEXPRESS_SG_API", Known.JTEXPRESS_SG_API)

        /** DACHSER. */
        @JvmField
        val DACHSER_WEB: ShipmentCarrier = ShipmentCarrier("DACHSER_WEB", Known.DACHSER_WEB)

        /** Flight Logistics Group. */
        @JvmField val FLIGHTLG: ShipmentCarrier = ShipmentCarrier("FLIGHTLG", Known.FLIGHTLG)

        /** Cago. */
        @JvmField val CAGO: ShipmentCarrier = ShipmentCarrier("CAGO", Known.CAGO)

        /** ComOne Express. */
        @JvmField
        val COM1_EXPRESS: ShipmentCarrier = ShipmentCarrier("COM1EXPRESS", Known.COM1_EXPRESS)

        /** Tonami. */
        @JvmField val TONAMI_FTP: ShipmentCarrier = ShipmentCarrier("TONAMI_FTP", Known.TONAMI_FTP)

        /** PACKFLEET. */
        @JvmField val PACKFLEET: ShipmentCarrier = ShipmentCarrier("PACKFLEET", Known.PACKFLEET)

        /** Purolator International. */
        @JvmField
        val PUROLATOR_INTERNATIONAL: ShipmentCarrier =
            ShipmentCarrier("PUROLATOR_INTERNATIONAL", Known.PUROLATOR_INTERNATIONAL)

        /** Wineshipping. */
        @JvmField
        val WINESHIPPING_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("WINESHIPPING_WEBHOOK", Known.WINESHIPPING_WEBHOOK)

        /** DHL Spain Domestic. */
        @JvmField
        val DHL_ES_SFTP: ShipmentCarrier = ShipmentCarrier("DHL_ES_SFTP", Known.DHL_ES_SFTP)

        /** 網家速配股份有限公司. */
        @JvmField val PCHOME_API: ShipmentCarrier = ShipmentCarrier("PCHOME_API", Known.PCHOME_API)

        /** Czech Post. */
        @JvmField
        val CESKAPOSTA_API: ShipmentCarrier =
            ShipmentCarrier("CESKAPOSTA_API", Known.CESKAPOSTA_API)

        /** Go Rush. */
        @JvmField val GORUSH: ShipmentCarrier = ShipmentCarrier("GORUSH", Known.GORUSH)

        /** HomeRunner. */
        @JvmField val HOMERUNNER: ShipmentCarrier = ShipmentCarrier("HOMERUNNER", Known.HOMERUNNER)

        /** Amazon order. */
        @JvmField
        val AMAZON_ORDER: ShipmentCarrier = ShipmentCarrier("AMAZON_ORDER", Known.AMAZON_ORDER)

        /** Estes Forwarding Worldwide. */
        @JvmField val EFWNOW_API: ShipmentCarrier = ShipmentCarrier("EFWNOW_API", Known.EFWNOW_API)

        /** CBL Logistica (API). */
        @JvmField
        val CBL_LOGISTICA_API: ShipmentCarrier =
            ShipmentCarrier("CBL_LOGISTICA_API", Known.CBL_LOGISTICA_API)

        /** NimbusPost. */
        @JvmField val NIMBUSPOST: ShipmentCarrier = ShipmentCarrier("NIMBUSPOST", Known.NIMBUSPOST)

        /** Logwin Logistics. */
        @JvmField
        val LOGWIN_LOGISTICS: ShipmentCarrier =
            ShipmentCarrier("LOGWIN_LOGISTICS", Known.LOGWIN_LOGISTICS)

        /** Sequoialog. */
        @JvmField val NOWLOG_API: ShipmentCarrier = ShipmentCarrier("NOWLOG_API", Known.NOWLOG_API)

        /** DPD Netherlands. */
        @JvmField val DPD_NL: ShipmentCarrier = ShipmentCarrier("DPD_NL", Known.DPD_NL)

        /** Dependable Supply Chain Services. */
        @JvmField
        val GODEPENDABLE: ShipmentCarrier = ShipmentCarrier("GODEPENDABLE", Known.GODEPENDABLE)

        /** Top Ideal Express. */
        @JvmField val ESDEX: ShipmentCarrier = ShipmentCarrier("ESDEX", Known.ESDEX)

        /** Kiitäjät. */
        @JvmField
        val LOGISYSTEMS_SFTP: ShipmentCarrier =
            ShipmentCarrier("LOGISYSTEMS_SFTP", Known.LOGISYSTEMS_SFTP)

        /** Expeditors. */
        @JvmField val EXPEDITORS: ShipmentCarrier = ShipmentCarrier("EXPEDITORS", Known.EXPEDITORS)

        /** Snt Global Etrax. */
        @JvmField
        val SNTGLOBAL_API: ShipmentCarrier = ShipmentCarrier("SNTGLOBAL_API", Known.SNTGLOBAL_API)

        /** ShipX. */
        @JvmField val SHIPX: ShipmentCarrier = ShipmentCarrier("SHIPX", Known.SHIPX)

        /** Quickstat Courier LLC. */
        @JvmField val QINTL_API: ShipmentCarrier = ShipmentCarrier("QINTL_API", Known.QINTL_API)

        /** Packs. */
        @JvmField val PACKS: ShipmentCarrier = ShipmentCarrier("PACKS", Known.PACKS)

        /** PostNL International. */
        @JvmField
        val POSTNL_INTERNATIONAL: ShipmentCarrier =
            ShipmentCarrier("POSTNL_INTERNATIONAL", Known.POSTNL_INTERNATIONAL)

        /** Amazon. */
        @JvmField
        val AMAZON_EMAIL_PUSH: ShipmentCarrier =
            ShipmentCarrier("AMAZON_EMAIL_PUSH", Known.AMAZON_EMAIL_PUSH)

        /** DHL. */
        @JvmField val DHL_API: ShipmentCarrier = ShipmentCarrier("DHL_API", Known.DHL_API)

        /** Shopee Express. */
        @JvmField val SPX: ShipmentCarrier = ShipmentCarrier("SPX", Known.SPX)

        /** AxleHire. */
        @JvmField val AXLEHIRE: ShipmentCarrier = ShipmentCarrier("AXLEHIRE", Known.AXLEHIRE)

        /** ICS COURIER. */
        @JvmField val ICSCOURIER: ShipmentCarrier = ShipmentCarrier("ICSCOURIER", Known.ICSCOURIER)

        /** Dialogo Logistica. */
        @JvmField
        val DIALOGO_LOGISTICA: ShipmentCarrier =
            ShipmentCarrier("DIALOGO_LOGISTICA", Known.DIALOGO_LOGISTICA)

        /** ShunBang Express. */
        @JvmField
        val SHUNBANG_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("SHUNBANG_EXPRESS", Known.SHUNBANG_EXPRESS)

        /** TCS. */
        @JvmField val TCS_API: ShipmentCarrier = ShipmentCarrier("TCS_API", Known.TCS_API)

        /** SF Express China. */
        @JvmField
        val SF_EXPRESS_CN: ShipmentCarrier = ShipmentCarrier("SF_EXPRESS_CN", Known.SF_EXPRESS_CN)

        /** Packeta. */
        @JvmField val PACKETA: ShipmentCarrier = ShipmentCarrier("PACKETA", Known.PACKETA)

        /** Teliway SIC Express. */
        @JvmField
        val SIC_TELIWAY: ShipmentCarrier = ShipmentCarrier("SIC_TELIWAY", Known.SIC_TELIWAY)

        /** Mondial Relay France. */
        @JvmField
        val MONDIALRELAY_FR: ShipmentCarrier =
            ShipmentCarrier("MONDIALRELAY_FR", Known.MONDIALRELAY_FR)

        /** InTime. */
        @JvmField val INTIME_FTP: ShipmentCarrier = ShipmentCarrier("INTIME_FTP", Known.INTIME_FTP)

        /** 京东物流. */
        @JvmField val JD_EXPRESS: ShipmentCarrier = ShipmentCarrier("JD_EXPRESS", Known.JD_EXPRESS)

        /** Fastbox. */
        @JvmField val FASTBOX: ShipmentCarrier = ShipmentCarrier("FASTBOX", Known.FASTBOX)

        /** Patheon Logistics. */
        @JvmField val PATHEON: ShipmentCarrier = ShipmentCarrier("PATHEON", Known.PATHEON)

        /** India Post Domestic. */
        @JvmField val INDIA_POST: ShipmentCarrier = ShipmentCarrier("INDIA_POST", Known.INDIA_POST)

        /** Tipsa Reference. */
        @JvmField val TIPSA_REF: ShipmentCarrier = ShipmentCarrier("TIPSA_REF", Known.TIPSA_REF)

        /** Eco Freight. */
        @JvmField val ECOFREIGHT: ShipmentCarrier = ShipmentCarrier("ECOFREIGHT", Known.ECOFREIGHT)

        /** VOX SOLUCION EMPRESARIAL SRL. */
        @JvmField val VOX: ShipmentCarrier = ShipmentCarrier("VOX", Known.VOX)

        /** Direct Freight Express. */
        @JvmField
        val DIRECTFREIGHT_AU_REF: ShipmentCarrier =
            ShipmentCarrier("DIRECTFREIGHT_AU_REF", Known.DIRECTFREIGHT_AU_REF)

        /** Best Transport. */
        @JvmField
        val BESTTRANSPORT_SFTP: ShipmentCarrier =
            ShipmentCarrier("BESTTRANSPORT_SFTP", Known.BESTTRANSPORT_SFTP)

        /** Australia Post. */
        @JvmField
        val AUSTRALIA_POST_API: ShipmentCarrier =
            ShipmentCarrier("AUSTRALIA_POST_API", Known.AUSTRALIA_POST_API)

        /** FragilePAK. */
        @JvmField
        val FRAGILEPAK_SFTP: ShipmentCarrier =
            ShipmentCarrier("FRAGILEPAK_SFTP", Known.FRAGILEPAK_SFTP)

        /** FlipXpress. */
        @JvmField val FLIPXP: ShipmentCarrier = ShipmentCarrier("FLIPXP", Known.FLIPXP)

        /** Value Logistics. */
        @JvmField
        val VALUE_WEBHOOK: ShipmentCarrier = ShipmentCarrier("VALUE_WEBHOOK", Known.VALUE_WEBHOOK)

        /** Daeshin. */
        @JvmField val DAESHIN: ShipmentCarrier = ShipmentCarrier("DAESHIN", Known.DAESHIN)

        /** Sherpa. */
        @JvmField val SHERPA: ShipmentCarrier = ShipmentCarrier("SHERPA", Known.SHERPA)

        /** Metropolitan Warehouse & Delivery. */
        @JvmField val MWD_API: ShipmentCarrier = ShipmentCarrier("MWD_API", Known.MWD_API)

        /** SmartKargo. */
        @JvmField val SMARTKARGO: ShipmentCarrier = ShipmentCarrier("SMARTKARGO", Known.SMARTKARGO)

        /** DNJ Express. */
        @JvmField
        val DNJ_EXPRESS: ShipmentCarrier = ShipmentCarrier("DNJ_EXPRESS", Known.DNJ_EXPRESS)

        /** Go People. */
        @JvmField val GOPEOPLE: ShipmentCarrier = ShipmentCarrier("GOPEOPLE", Known.GOPEOPLE)

        /** mySendle. */
        @JvmField
        val MYSENDLE_API: ShipmentCarrier = ShipmentCarrier("MYSENDLE_API", Known.MYSENDLE_API)

        /** Aramex. */
        @JvmField val ARAMEX_API: ShipmentCarrier = ShipmentCarrier("ARAMEX_API", Known.ARAMEX_API)

        /** Pidge. */
        @JvmField val PIDGE: ShipmentCarrier = ShipmentCarrier("PIDGE", Known.PIDGE)

        /** TP Logistic. */
        @JvmField
        val THAIPARCELS: ShipmentCarrier = ShipmentCarrier("THAIPARCELS", Known.THAIPARCELS)

        /** Panther Reference. */
        @JvmField
        val PANTHER_REFERENCE_API: ShipmentCarrier =
            ShipmentCarrier("PANTHER_REFERENCE_API", Known.PANTHER_REFERENCE_API)

        /** Posta Plus. */
        @JvmField val POSTAPLUS: ShipmentCarrier = ShipmentCarrier("POSTAPLUS", Known.POSTAPLUS)

        /** BUFFALO. */
        @JvmField val BUFFALO: ShipmentCarrier = ShipmentCarrier("BUFFALO", Known.BUFFALO)

        /** U-ENVIOS. */
        @JvmField val U_ENVIOS: ShipmentCarrier = ShipmentCarrier("U_ENVIOS", Known.U_ENVIOS)

        /** Elite Express. */
        @JvmField val ELITE_CO: ShipmentCarrier = ShipmentCarrier("ELITE_CO", Known.ELITE_CO)

        /** Roche Internal Courier. */
        @JvmField
        val ROCHE_INTERNAL_SFTP: ShipmentCarrier =
            ShipmentCarrier("ROCHE_INTERNAL_SFTP", Known.ROCHE_INTERNAL_SFTP)

        /** DB Schenker Iceland. */
        @JvmField
        val DBSCHENKER_ICELAND: ShipmentCarrier =
            ShipmentCarrier("DBSCHENKER_ICELAND", Known.DBSCHENKER_ICELAND)

        /** TNT France Reference. */
        @JvmField
        val TNT_FR_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("TNT_FR_REFERENCE", Known.TNT_FR_REFERENCE)

        /** Newgistics API. */
        @JvmField
        val NEWGISTICSAPI: ShipmentCarrier = ShipmentCarrier("NEWGISTICSAPI", Known.NEWGISTICSAPI)

        /** Glovo. */
        @JvmField val GLOVO: ShipmentCarrier = ShipmentCarrier("GLOVO", Known.GLOVO)

        /** G.I.G. */
        @JvmField
        val GWLOGIS_API: ShipmentCarrier = ShipmentCarrier("GWLOGIS_API", Known.GWLOGIS_API)

        /** Spreetail. */
        @JvmField
        val SPREETAIL_API: ShipmentCarrier = ShipmentCarrier("SPREETAIL_API", Known.SPREETAIL_API)

        /** Moova. */
        @JvmField val MOOVA: ShipmentCarrier = ShipmentCarrier("MOOVA", Known.MOOVA)

        /** Plycon Transportation Group. */
        @JvmField
        val PLYCONGROUP: ShipmentCarrier = ShipmentCarrier("PLYCONGROUP", Known.PLYCONGROUP)

        /** USPS Informed Visibility - Webhook. */
        @JvmField
        val USPS_WEBHOOK: ShipmentCarrier = ShipmentCarrier("USPS_WEBHOOK", Known.USPS_WEBHOOK)

        /** maergo. */
        @JvmField
        val REIMAGINEDELIVERY: ShipmentCarrier =
            ShipmentCarrier("REIMAGINEDELIVERY", Known.REIMAGINEDELIVERY)

        /** Eurodifarm. */
        @JvmField val EDF_FTP: ShipmentCarrier = ShipmentCarrier("EDF_FTP", Known.EDF_FTP)

        /** DAO365. */
        @JvmField val DAO365: ShipmentCarrier = ShipmentCarrier("DAO365", Known.DAO365)

        /** BioCair. */
        @JvmField
        val BIOCAIR_FTP: ShipmentCarrier = ShipmentCarrier("BIOCAIR_FTP", Known.BIOCAIR_FTP)

        /** Ransa. */
        @JvmField
        val RANSA_WEBHOOK: ShipmentCarrier = ShipmentCarrier("RANSA_WEBHOOK", Known.RANSA_WEBHOOK)

        /** SHIPXPRESS. */
        @JvmField val SHIPXPRES: ShipmentCarrier = ShipmentCarrier("SHIPXPRES", Known.SHIPXPRES)

        /** Courant Plus. */
        @JvmField
        val COURANT_PLUS_API: ShipmentCarrier =
            ShipmentCarrier("COURANT_PLUS_API", Known.COURANT_PLUS_API)

        /** SHIPA. */
        @JvmField val SHIPA: ShipmentCarrier = ShipmentCarrier("SHIPA", Known.SHIPA)

        /** Home Logistics. */
        @JvmField
        val HOMELOGISTICS: ShipmentCarrier = ShipmentCarrier("HOMELOGISTICS", Known.HOMELOGISTICS)

        /** DX. */
        @JvmField val DX: ShipmentCarrier = ShipmentCarrier("DX", Known.DX)

        /** Poste Italiane Paccocelere. */
        @JvmField
        val POSTE_ITALIANE_PACCOCELERE: ShipmentCarrier =
            ShipmentCarrier("POSTE_ITALIANE_PACCOCELERE", Known.POSTE_ITALIANE_PACCOCELERE)

        /** Toll Group. */
        @JvmField
        val TOLL_WEBHOOK: ShipmentCarrier = ShipmentCarrier("TOLL_WEBHOOK", Known.TOLL_WEBHOOK)

        /** LCT do Brasil. */
        @JvmField val LCTBR_API: ShipmentCarrier = ShipmentCarrier("LCTBR_API", Known.LCTBR_API)

        /** DX Freight. */
        @JvmField val DX_FREIGHT: ShipmentCarrier = ShipmentCarrier("DX_FREIGHT", Known.DX_FREIGHT)

        /** DHL Express. */
        @JvmField val DHL_SFTP: ShipmentCarrier = ShipmentCarrier("DHL_SFTP", Known.DHL_SFTP)

        /** Shiprocket X. */
        @JvmField val SHIPROCKET: ShipmentCarrier = ShipmentCarrier("SHIPROCKET", Known.SHIPROCKET)

        /** Uber. */
        @JvmField
        val UBER_WEBHOOK: ShipmentCarrier = ShipmentCarrier("UBER_WEBHOOK", Known.UBER_WEBHOOK)

        /** Stat Overnight. */
        @JvmField
        val STATOVERNIGHT: ShipmentCarrier = ShipmentCarrier("STATOVERNIGHT", Known.STATOVERNIGHT)

        /** Burd Delivery. */
        @JvmField val BURD: ShipmentCarrier = ShipmentCarrier("BURD", Known.BURD)

        /** Fastship Express. */
        @JvmField val FASTSHIP: ShipmentCarrier = ShipmentCarrier("FASTSHIP", Known.FASTSHIP)

        /** IB Venture. */
        @JvmField
        val IBVENTURE_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("IBVENTURE_WEBHOOK", Known.IBVENTURE_WEBHOOK)

        /** Gati-KWE. */
        @JvmField
        val GATI_KWE_API: ShipmentCarrier = ShipmentCarrier("GATI_KWE_API", Known.GATI_KWE_API)

        /** CryoPDP. */
        @JvmField
        val CRYOPDP_FTP: ShipmentCarrier = ShipmentCarrier("CRYOPDP_FTP", Known.CRYOPDP_FTP)

        /** HUBBED. */
        @JvmField val HUBBED: ShipmentCarrier = ShipmentCarrier("HUBBED", Known.HUBBED)

        /** Tipsa API. */
        @JvmField val TIPSA_API: ShipmentCarrier = ShipmentCarrier("TIPSA_API", Known.TIPSA_API)

        /** Aras Cargo. */
        @JvmField val ARASKARGO: ShipmentCarrier = ShipmentCarrier("ARASKARGO", Known.ARASKARGO)

        /** Thijs Logistiek. */
        @JvmField val THIJS_NL: ShipmentCarrier = ShipmentCarrier("THIJS_NL", Known.THIJS_NL)

        /** ATS Healthcare. */
        @JvmField
        val ATSHEALTHCARE_REFERENCE: ShipmentCarrier =
            ShipmentCarrier("ATSHEALTHCARE_REFERENCE", Known.ATSHEALTHCARE_REFERENCE)

        /** 99minutos. */
        @JvmField val _99_MINUTOS: ShipmentCarrier = ShipmentCarrier("99MINUTOS", Known._99_MINUTOS)

        /** Hellenic (Greece) Post. */
        @JvmField
        val HELLENIC_POST: ShipmentCarrier = ShipmentCarrier("HELLENIC_POST", Known.HELLENIC_POST)

        /** HSM Global. */
        @JvmField val HSM_GLOBAL: ShipmentCarrier = ShipmentCarrier("HSM_GLOBAL", Known.HSM_GLOBAL)

        /** MNX. */
        @JvmField val MNX: ShipmentCarrier = ShipmentCarrier("MNX", Known.MNX)

        /** N&M Transfer Co., Inc.. */
        @JvmField val NMTRANSFER: ShipmentCarrier = ShipmentCarrier("NMTRANSFER", Known.NMTRANSFER)

        /** Logysto. */
        @JvmField val LOGYSTO: ShipmentCarrier = ShipmentCarrier("LOGYSTO", Known.LOGYSTO)

        /** India Post International. */
        @JvmField
        val INDIA_POST_INT: ShipmentCarrier =
            ShipmentCarrier("INDIA_POST_INT", Known.INDIA_POST_INT)

        /** Swiship IN. */
        @JvmField
        val AMAZON_FBA_SWISHIP_IN: ShipmentCarrier =
            ShipmentCarrier("AMAZON_FBA_SWISHIP_IN", Known.AMAZON_FBA_SWISHIP_IN)

        /** SRT Transport. */
        @JvmField
        val SRT_TRANSPORT: ShipmentCarrier = ShipmentCarrier("SRT_TRANSPORT", Known.SRT_TRANSPORT)

        /** Bomi Group. */
        @JvmField val BOMI: ShipmentCarrier = ShipmentCarrier("BOMI", Known.BOMI)

        /** Deliverr. */
        @JvmField
        val DELIVERR_SFTP: ShipmentCarrier = ShipmentCarrier("DELIVERR_SFTP", Known.DELIVERR_SFTP)

        /** HSDEXPRESS. */
        @JvmField val HSDEXPRESS: ShipmentCarrier = ShipmentCarrier("HSDEXPRESS", Known.HSDEXPRESS)

        /** SimpleTire. */
        @JvmField
        val SIMPLETIRE_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("SIMPLETIRE_WEBHOOK", Known.SIMPLETIRE_WEBHOOK)

        /** Hunter Express. */
        @JvmField
        val HUNTER_EXPRESS_SFTP: ShipmentCarrier =
            ShipmentCarrier("HUNTER_EXPRESS_SFTP", Known.HUNTER_EXPRESS_SFTP)

        /** UPS. */
        @JvmField val UPS_API: ShipmentCarrier = ShipmentCarrier("UPS_API", Known.UPS_API)

        /** WOO YOUNG LOGISTICS CO.,LTD.. */
        @JvmField
        val WOOYOUNG_LOGISTICS_SFTP: ShipmentCarrier =
            ShipmentCarrier("WOOYOUNG_LOGISTICS_SFTP", Known.WOOYOUNG_LOGISTICS_SFTP)

        /** PHSE. */
        @JvmField val PHSE_API: ShipmentCarrier = ShipmentCarrier("PHSE_API", Known.PHSE_API)

        /** Wish. */
        @JvmField
        val WISH_EMAIL_PUSH: ShipmentCarrier =
            ShipmentCarrier("WISH_EMAIL_PUSH", Known.WISH_EMAIL_PUSH)

        /** Northline. */
        @JvmField val NORTHLINE: ShipmentCarrier = ShipmentCarrier("NORTHLINE", Known.NORTHLINE)

        /** Med Africa Logistics. */
        @JvmField val MEDAFRICA: ShipmentCarrier = ShipmentCarrier("MEDAFRICA", Known.MEDAFRICA)

        /** DPD Austria. */
        @JvmField
        val DPD_AT_SFTP: ShipmentCarrier = ShipmentCarrier("DPD_AT_SFTP", Known.DPD_AT_SFTP)

        /** Anteraja. */
        @JvmField val ANTERAJA: ShipmentCarrier = ShipmentCarrier("ANTERAJA", Known.ANTERAJA)

        /** DHL Global Forwarding API. */
        @JvmField
        val DHL_GLOBAL_FORWARDING_API: ShipmentCarrier =
            ShipmentCarrier("DHL_GLOBAL_FORWARDING_API", Known.DHL_GLOBAL_FORWARDING_API)

        /** LBC EXPRESS INC.. */
        @JvmField
        val LBCEXPRESS_API: ShipmentCarrier =
            ShipmentCarrier("LBCEXPRESS_API", Known.LBCEXPRESS_API)

        /** Sims Global. */
        @JvmField val SIMSGLOBAL: ShipmentCarrier = ShipmentCarrier("SIMSGLOBAL", Known.SIMSGLOBAL)

        /** CDL Last Mile. */
        @JvmField
        val CDLDELIVERS: ShipmentCarrier = ShipmentCarrier("CDLDELIVERS", Known.CDLDELIVERS)

        /** TYP. */
        @JvmField val TYP: ShipmentCarrier = ShipmentCarrier("TYP", Known.TYP)

        /** Testing Courier. */
        @JvmField
        val TESTING_COURIER_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("TESTING_COURIER_WEBHOOK", Known.TESTING_COURIER_WEBHOOK)

        /** Pandago. */
        @JvmField
        val PANDAGO_API: ShipmentCarrier = ShipmentCarrier("PANDAGO_API", Known.PANDAGO_API)

        /** Royal Mail. */
        @JvmField
        val ROYAL_MAIL_FTP: ShipmentCarrier =
            ShipmentCarrier("ROYAL_MAIL_FTP", Known.ROYAL_MAIL_FTP)

        /** Thunder Express Australia. */
        @JvmField
        val THUNDEREXPRESS: ShipmentCarrier =
            ShipmentCarrier("THUNDEREXPRESS", Known.THUNDEREXPRESS)

        /** Secretlab. */
        @JvmField
        val SECRETLAB_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("SECRETLAB_WEBHOOK", Known.SECRETLAB_WEBHOOK)

        /** Setel Express. */
        @JvmField val SETEL: ShipmentCarrier = ShipmentCarrier("SETEL", Known.SETEL)

        /** JD Worldwide. */
        @JvmField
        val JD_WORLDWIDE: ShipmentCarrier = ShipmentCarrier("JD_WORLDWIDE", Known.JD_WORLDWIDE)

        /** DPD Russia. */
        @JvmField val DPD_RU_API: ShipmentCarrier = ShipmentCarrier("DPD_RU_API", Known.DPD_RU_API)

        /** Argents Express Group. */
        @JvmField
        val ARGENTS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("ARGENTS_WEBHOOK", Known.ARGENTS_WEBHOOK)

        /** Post ONE. */
        @JvmField val POSTONE: ShipmentCarrier = ShipmentCarrier("POSTONE", Known.POSTONE)

        /** Tusk Logistics. */
        @JvmField
        val TUSKLOGISTICS: ShipmentCarrier = ShipmentCarrier("TUSKLOGISTICS", Known.TUSKLOGISTICS)

        /** Rhenus Logistics UK. */
        @JvmField
        val RHENUS_UK_API: ShipmentCarrier = ShipmentCarrier("RHENUS_UK_API", Known.RHENUS_UK_API)

        /** Yamato Singapore. */
        @JvmField
        val TAQBIN_SG_API: ShipmentCarrier = ShipmentCarrier("TAQBIN_SG_API", Known.TAQBIN_SG_API)

        /** Inntralog GmbH. */
        @JvmField
        val INNTRALOG_SFTP: ShipmentCarrier =
            ShipmentCarrier("INNTRALOG_SFTP", Known.INNTRALOG_SFTP)

        /** Day & Ross. */
        @JvmField val DAYROSS: ShipmentCarrier = ShipmentCarrier("DAYROSS", Known.DAYROSS)

        /** Correos Express (API). */
        @JvmField
        val CORREOSEXPRESS_API: ShipmentCarrier =
            ShipmentCarrier("CORREOSEXPRESS_API", Known.CORREOSEXPRESS_API)

        /** International Seur API. */
        @JvmField
        val INTERNATIONAL_SEUR_API: ShipmentCarrier =
            ShipmentCarrier("INTERNATIONAL_SEUR_API", Known.INTERNATIONAL_SEUR_API)

        /** Yodel API. */
        @JvmField val YODEL_API: ShipmentCarrier = ShipmentCarrier("YODEL_API", Known.YODEL_API)

        /** Hero Express. */
        @JvmField
        val HEROEXPRESS: ShipmentCarrier = ShipmentCarrier("HEROEXPRESS", Known.HEROEXPRESS)

        /** DHL supply chain India. */
        @JvmField
        val DHL_SUPPLYCHAIN_IN: ShipmentCarrier =
            ShipmentCarrier("DHL_SUPPLYCHAIN_IN", Known.DHL_SUPPLYCHAIN_IN)

        /** Urgent Cargus. */
        @JvmField
        val URGENT_CARGUS: ShipmentCarrier = ShipmentCarrier("URGENT_CARGUS", Known.URGENT_CARGUS)

        /** FRONTdoor Collective. */
        @JvmField
        val FRONTDOORCORP: ShipmentCarrier = ShipmentCarrier("FRONTDOORCORP", Known.FRONTDOORCORP)

        /** J&T Express Philippines. */
        @JvmField
        val JTEXPRESS_PH: ShipmentCarrier = ShipmentCarrier("JTEXPRESS_PH", Known.JTEXPRESS_PH)

        /** Parcelstars. */
        @JvmField
        val PARCELSTARS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("PARCELSTARS_WEBHOOK", Known.PARCELSTARS_WEBHOOK)

        /** DPD Slovakia. */
        @JvmField
        val DPD_SK_SFTP: ShipmentCarrier = ShipmentCarrier("DPD_SK_SFTP", Known.DPD_SK_SFTP)

        /** Movianto. */
        @JvmField val MOVIANTO: ShipmentCarrier = ShipmentCarrier("MOVIANTO", Known.MOVIANTO)

        /** Ozeparts Shipping. */
        @JvmField
        val OZEPARTS_SHIPPING: ShipmentCarrier =
            ShipmentCarrier("OZEPARTS_SHIPPING", Known.OZEPARTS_SHIPPING)

        /** KargomKolay (CargoMini). */
        @JvmField
        val KARGOMKOLAY: ShipmentCarrier = ShipmentCarrier("KARGOMKOLAY", Known.KARGOMKOLAY)

        /** Trunkrs. */
        @JvmField val TRUNKRS: ShipmentCarrier = ShipmentCarrier("TRUNKRS", Known.TRUNKRS)

        /** Omni Returns. */
        @JvmField
        val OMNIRPS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("OMNIRPS_WEBHOOK", Known.OMNIRPS_WEBHOOK)

        /** Chile Express. */
        @JvmField
        val CHILEXPRESS: ShipmentCarrier = ShipmentCarrier("CHILEXPRESS", Known.CHILEXPRESS)

        /** Testing Courier. */
        @JvmField
        val TESTING_COURIER: ShipmentCarrier =
            ShipmentCarrier("TESTING_COURIER", Known.TESTING_COURIER)

        /** JNE (API). */
        @JvmField val JNE_API: ShipmentCarrier = ShipmentCarrier("JNE_API", Known.JNE_API)

        /** BJS Distribution, Storage & Couriers - FTP. */
        @JvmField
        val BJSHOMEDELIVERY_FTP: ShipmentCarrier =
            ShipmentCarrier("BJSHOMEDELIVERY_FTP", Known.BJSHOMEDELIVERY_FTP)

        /** D Express. */
        @JvmField
        val DEXPRESS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("DEXPRESS_WEBHOOK", Known.DEXPRESS_WEBHOOK)

        /** USPS API. */
        @JvmField val USPS_API: ShipmentCarrier = ShipmentCarrier("USPS_API", Known.USPS_API)

        /** TransVirtual. */
        @JvmField
        val TRANSVIRTUAL: ShipmentCarrier = ShipmentCarrier("TRANSVIRTUAL", Known.TRANSVIRTUAL)

        /** solistica. */
        @JvmField
        val SOLISTICA_API: ShipmentCarrier = ShipmentCarrier("SOLISTICA_API", Known.SOLISTICA_API)

        /** Chienventure. */
        @JvmField
        val CHIENVENTURE_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("CHIENVENTURE_WEBHOOK", Known.CHIENVENTURE_WEBHOOK)

        /** DPD UK. */
        @JvmField
        val DPD_UK_SFTP: ShipmentCarrier = ShipmentCarrier("DPD_UK_SFTP", Known.DPD_UK_SFTP)

        /** InPost. */
        @JvmField val INPOST_UK: ShipmentCarrier = ShipmentCarrier("INPOST_UK", Known.INPOST_UK)

        /** Javit. */
        @JvmField val JAVIT: ShipmentCarrier = ShipmentCarrier("JAVIT", Known.JAVIT)

        /** ZTO Express China. */
        @JvmField
        val ZTO_DOMESTIC: ShipmentCarrier = ShipmentCarrier("ZTO_DOMESTIC", Known.ZTO_DOMESTIC)

        /** DHL Global Forwarding Guatemala. */
        @JvmField val DHL_GT_API: ShipmentCarrier = ShipmentCarrier("DHL_GT_API", Known.DHL_GT_API)

        /** CEVA Package. */
        @JvmField
        val CEVA_TRACKING: ShipmentCarrier = ShipmentCarrier("CEVA_TRACKING", Known.CEVA_TRACKING)

        /** Komon Express. */
        @JvmField
        val KOMON_EXPRESS: ShipmentCarrier = ShipmentCarrier("KOMON_EXPRESS", Known.KOMON_EXPRESS)

        /** East West Courier Pte Ltd. */
        @JvmField
        val EASTWESTCOURIER_FTP: ShipmentCarrier =
            ShipmentCarrier("EASTWESTCOURIER_FTP", Known.EASTWESTCOURIER_FTP)

        /** Danniao. */
        @JvmField val DANNIAO: ShipmentCarrier = ShipmentCarrier("DANNIAO", Known.DANNIAO)

        /** Spectran. */
        @JvmField val SPECTRAN: ShipmentCarrier = ShipmentCarrier("SPECTRAN", Known.SPECTRAN)

        /** Deliver-iT. */
        @JvmField val DELIVER_IT: ShipmentCarrier = ShipmentCarrier("DELIVER_IT", Known.DELIVER_IT)

        /** Relais Colis. */
        @JvmField
        val RELAISCOLIS: ShipmentCarrier = ShipmentCarrier("RELAISCOLIS", Known.RELAISCOLIS)

        /** GLS Spain. */
        @JvmField
        val GLS_SPAIN_API: ShipmentCarrier = ShipmentCarrier("GLS_SPAIN_API", Known.GLS_SPAIN_API)

        /** PostPlus. */
        @JvmField val POSTPLUS: ShipmentCarrier = ShipmentCarrier("POSTPLUS", Known.POSTPLUS)

        /** Airterra. */
        @JvmField val AIRTERRA: ShipmentCarrier = ShipmentCarrier("AIRTERRA", Known.AIRTERRA)

        /** GIO Express Ecourier. */
        @JvmField
        val GIO_ECOURIER_API: ShipmentCarrier =
            ShipmentCarrier("GIO_ECOURIER_API", Known.GIO_ECOURIER_API)

        /** DPD Switzerland. */
        @JvmField
        val DPD_CH_SFTP: ShipmentCarrier = ShipmentCarrier("DPD_CH_SFTP", Known.DPD_CH_SFTP)

        /** FedEx®. */
        @JvmField val FEDEX_API: ShipmentCarrier = ShipmentCarrier("FEDEX_API", Known.FEDEX_API)

        /** INTERSMARTTRANS & SOLUTIONS SL. */
        @JvmField
        val INTERSMARTTRANS: ShipmentCarrier =
            ShipmentCarrier("INTERSMARTTRANS", Known.INTERSMARTTRANS)

        /** Hermes UK. */
        @JvmField
        val HERMES_UK_SFTP: ShipmentCarrier =
            ShipmentCarrier("HERMES_UK_SFTP", Known.HERMES_UK_SFTP)

        /** Exelot Ltd.. */
        @JvmField val EXELOT_FTP: ShipmentCarrier = ShipmentCarrier("EXELOT_FTP", Known.EXELOT_FTP)

        /** DHL GLOBAL FORWARDING PANAMÁ. */
        @JvmField val DHL_PA_API: ShipmentCarrier = ShipmentCarrier("DHL_PA_API", Known.DHL_PA_API)

        /** Vir Transport. */
        @JvmField
        val VIRTRANSPORT_SFTP: ShipmentCarrier =
            ShipmentCarrier("VIRTRANSPORT_SFTP", Known.VIRTRANSPORT_SFTP)

        /** Worldnet Logistics. */
        @JvmField val WORLDNET: ShipmentCarrier = ShipmentCarrier("WORLDNET", Known.WORLDNET)

        /** Instabox. */
        @JvmField
        val INSTABOX_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("INSTABOX_WEBHOOK", Known.INSTABOX_WEBHOOK)

        /** Keuhne + Nagel Global. */
        @JvmField val KNG: ShipmentCarrier = ShipmentCarrier("KNG", Known.KNG)

        /** Flash Express. */
        @JvmField
        val FLASHEXPRESS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("FLASHEXPRESS_WEBHOOK", Known.FLASHEXPRESS_WEBHOOK)

        /** Magyar Posta. */
        @JvmField
        val MAGYAR_POSTA_API: ShipmentCarrier =
            ShipmentCarrier("MAGYAR_POSTA_API", Known.MAGYAR_POSTA_API)

        /** WeShip. */
        @JvmField val WESHIP_API: ShipmentCarrier = ShipmentCarrier("WESHIP_API", Known.WESHIP_API)

        /** Ohi. */
        @JvmField
        val OHI_WEBHOOK: ShipmentCarrier = ShipmentCarrier("OHI_WEBHOOK", Known.OHI_WEBHOOK)

        /** MUDITA. */
        @JvmField val MUDITA: ShipmentCarrier = ShipmentCarrier("MUDITA", Known.MUDITA)

        /** Bluedart. */
        @JvmField
        val BLUEDART_API: ShipmentCarrier = ShipmentCarrier("BLUEDART_API", Known.BLUEDART_API)

        /** T-cat. */
        @JvmField val T_CAT_API: ShipmentCarrier = ShipmentCarrier("T_CAT_API", Known.T_CAT_API)

        /** ADS Express. */
        @JvmField val ADS: ShipmentCarrier = ShipmentCarrier("ADS", Known.ADS)

        /** HR Parcel. */
        @JvmField val HERMES_IT: ShipmentCarrier = ShipmentCarrier("HERMES_IT", Known.HERMES_IT)

        /** FitzMark. */
        @JvmField
        val FITZMARK_API: ShipmentCarrier = ShipmentCarrier("FITZMARK_API", Known.FITZMARK_API)

        /** Posti API. */
        @JvmField val POSTI_API: ShipmentCarrier = ShipmentCarrier("POSTI_API", Known.POSTI_API)

        /** SMSA Express. */
        @JvmField
        val SMSA_EXPRESS_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("SMSA_EXPRESS_WEBHOOK", Known.SMSA_EXPRESS_WEBHOOK)

        /** Tamer Logistics. */
        @JvmField
        val TAMERGROUP_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("TAMERGROUP_WEBHOOK", Known.TAMERGROUP_WEBHOOK)

        /** Livrapide. */
        @JvmField val LIVRAPIDE: ShipmentCarrier = ShipmentCarrier("LIVRAPIDE", Known.LIVRAPIDE)

        /** Nippon Express. */
        @JvmField
        val NIPPON_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("NIPPON_EXPRESS", Known.NIPPON_EXPRESS)

        /** Better Trucks. */
        @JvmField
        val BETTERTRUCKS: ShipmentCarrier = ShipmentCarrier("BETTERTRUCKS", Known.BETTERTRUCKS)

        /** FAN COURIER EXPRESS. */
        @JvmField val FAN: ShipmentCarrier = ShipmentCarrier("FAN", Known.FAN)

        /** USPS Flats (Pitney Bowes). */
        @JvmField
        val PB_USPSFLATS_FTP: ShipmentCarrier =
            ShipmentCarrier("PB_USPSFLATS_FTP", Known.PB_USPSFLATS_FTP)

        /** Parcel Right. */
        @JvmField
        val PARCELRIGHT: ShipmentCarrier = ShipmentCarrier("PARCELRIGHT", Known.PARCELRIGHT)

        /** iThink Logistics. */
        @JvmField
        val ITHINKLOGISTICS: ShipmentCarrier =
            ShipmentCarrier("ITHINKLOGISTICS", Known.ITHINKLOGISTICS)

        /** Kerry Logistics. */
        @JvmField
        val KERRY_EXPRESS_TH_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("KERRY_EXPRESS_TH_WEBHOOK", Known.KERRY_EXPRESS_TH_WEBHOOK)

        /** eCoutier. */
        @JvmField val ECOUTIER: ShipmentCarrier = ShipmentCarrier("ECOUTIER", Known.ECOUTIER)

        /** SENHONG INTERNATIONAL LOGISTICS. */
        @JvmField val SHOWL: ShipmentCarrier = ShipmentCarrier("SHOWL", Known.SHOWL)

        /** BRT Bartolini API. */
        @JvmField val BRT_IT_API: ShipmentCarrier = ShipmentCarrier("BRT_IT_API", Known.BRT_IT_API)

        /** Rixon Logistics. */
        @JvmField
        val RIXONHK_API: ShipmentCarrier = ShipmentCarrier("RIXONHK_API", Known.RIXONHK_API)

        /** DB Schenker. */
        @JvmField
        val DBSCHENKER_API: ShipmentCarrier =
            ShipmentCarrier("DBSCHENKER_API", Known.DBSCHENKER_API)

        /** Ilyang logistics. */
        @JvmField
        val ILYANGLOGIS: ShipmentCarrier = ShipmentCarrier("ILYANGLOGIS", Known.ILYANGLOGIS)

        /** Mail Boxes Etc.. */
        @JvmField
        val MAIL_BOX_ETC: ShipmentCarrier = ShipmentCarrier("MAIL_BOX_ETC", Known.MAIL_BOX_ETC)

        /** WeShip. */
        @JvmField val WESHIP: ShipmentCarrier = ShipmentCarrier("WESHIP", Known.WESHIP)

        /** DHL eCommerce Solutions. */
        @JvmField
        val DHL_GLOBAL_MAIL_API: ShipmentCarrier =
            ShipmentCarrier("DHL_GLOBAL_MAIL_API", Known.DHL_GLOBAL_MAIL_API)

        /** Activos24. */
        @JvmField
        val ACTIVOS24_API: ShipmentCarrier = ShipmentCarrier("ACTIVOS24_API", Known.ACTIVOS24_API)

        /** ATS Healthcare. */
        @JvmField
        val ATSHEALTHCARE: ShipmentCarrier = ShipmentCarrier("ATSHEALTHCARE", Known.ATSHEALTHCARE)

        /** Luwjistik. */
        @JvmField val LUWJISTIK: ShipmentCarrier = ShipmentCarrier("LUWJISTIK", Known.LUWJISTIK)

        /** Gebrüder Weiss. */
        @JvmField val GW_WORLD: ShipmentCarrier = ShipmentCarrier("GW_WORLD", Known.GW_WORLD)

        /** fairsenden. */
        @JvmField
        val FAIRSENDEN_API: ShipmentCarrier =
            ShipmentCarrier("FAIRSENDEN_API", Known.FAIRSENDEN_API)

        /** SerVIP. */
        @JvmField
        val SERVIP_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("SERVIP_WEBHOOK", Known.SERVIP_WEBHOOK)

        /** Swiship. */
        @JvmField val SWISHIP: ShipmentCarrier = ShipmentCarrier("SWISHIP", Known.SWISHIP)

        /** Transport Ambientales. */
        @JvmField val TANET: ShipmentCarrier = ShipmentCarrier("TANET", Known.TANET)

        /** SHENZHEN HOTSIN CARGO INT'L FORWARDING CO.,LTD. */
        @JvmField
        val HOTSIN_CARGO: ShipmentCarrier = ShipmentCarrier("HOTSIN_CARGO", Known.HOTSIN_CARGO)

        /** Direx. */
        @JvmField val DIREX: ShipmentCarrier = ShipmentCarrier("DIREX", Known.DIREX)

        /** HuanTong. */
        @JvmField val HUANTONG: ShipmentCarrier = ShipmentCarrier("HUANTONG", Known.HUANTONG)

        /** iMile. */
        @JvmField val IMILE_API: ShipmentCarrier = ShipmentCarrier("IMILE_API", Known.IMILE_API)

        /** Au Express. */
        @JvmField val AUEXPRESS: ShipmentCarrier = ShipmentCarrier("AUEXPRESS", Known.AUEXPRESS)

        /** NYT SUPPLY CHAIN LOGISTICS Co.,LTD. */
        @JvmField
        val NYTLOGISTICS: ShipmentCarrier = ShipmentCarrier("NYTLOGISTICS", Known.NYTLOGISTICS)

        /** DSV Futurewave. */
        @JvmField
        val DSV_REFERENCE: ShipmentCarrier = ShipmentCarrier("DSV_REFERENCE", Known.DSV_REFERENCE)

        /** Novofarma. */
        @JvmField
        val NOVOFARMA_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("NOVOFARMA_WEBHOOK", Known.NOVOFARMA_WEBHOOK)

        /** AIT. */
        @JvmField
        val AITWORLDWIDE_SFTP: ShipmentCarrier =
            ShipmentCarrier("AITWORLDWIDE_SFTP", Known.AITWORLDWIDE_SFTP)

        /** Olive. */
        @JvmField val SHOPOLIVE: ShipmentCarrier = ShipmentCarrier("SHOPOLIVE", Known.SHOPOLIVE)

        /** Fast & Furious. */
        @JvmField val FNF_ZA: ShipmentCarrier = ShipmentCarrier("FNF_ZA", Known.FNF_ZA)

        /** DHL eCommerce Greater China. */
        @JvmField
        val DHL_ECOMMERCE_GC: ShipmentCarrier =
            ShipmentCarrier("DHL_ECOMMERCE_GC", Known.DHL_ECOMMERCE_GC)

        /** Fetchr. */
        @JvmField val FETCHR: ShipmentCarrier = ShipmentCarrier("FETCHR", Known.FETCHR)

        /** Starlinks Global. */
        @JvmField
        val STARLINKS_API: ShipmentCarrier = ShipmentCarrier("STARLINKS_API", Known.STARLINKS_API)

        /** YYEXPRESS. */
        @JvmField val YYEXPRESS: ShipmentCarrier = ShipmentCarrier("YYEXPRESS", Known.YYEXPRESS)

        /** Servientrega. */
        @JvmField
        val SERVIENTREGA: ShipmentCarrier = ShipmentCarrier("SERVIENTREGA", Known.SERVIENTREGA)

        /** HanJin. */
        @JvmField val HANJIN: ShipmentCarrier = ShipmentCarrier("HANJIN", Known.HANJIN)

        /** Spanish Seur. */
        @JvmField
        val SPANISH_SEUR_FTP: ShipmentCarrier =
            ShipmentCarrier("SPANISH_SEUR_FTP", Known.SPANISH_SEUR_FTP)

        /** DX (B2B). */
        @JvmField
        val DX_B2_B_CONNUM: ShipmentCarrier = ShipmentCarrier("DX_B2B_CONNUM", Known.DX_B2_B_CONNUM)

        /** Helthjem. */
        @JvmField
        val HELTHJEM_API: ShipmentCarrier = ShipmentCarrier("HELTHJEM_API", Known.HELTHJEM_API)

        /** Inexpost. */
        @JvmField val INEXPOST: ShipmentCarrier = ShipmentCarrier("INEXPOST", Known.INEXPOST)

        /** A2B Express Logistics. */
        @JvmField val A2_B_BA: ShipmentCarrier = ShipmentCarrier("A2B_BA", Known.A2_B_BA)

        /** Rhenus Logistics. */
        @JvmField
        val RHENUS_GROUP: ShipmentCarrier = ShipmentCarrier("RHENUS_GROUP", Known.RHENUS_GROUP)

        /** Sber Logistics. */
        @JvmField
        val SBERLOGISTICS_RU: ShipmentCarrier =
            ShipmentCarrier("SBERLOGISTICS_RU", Known.SBERLOGISTICS_RU)

        /** Malca-Amit. */
        @JvmField val MALCA_AMIT: ShipmentCarrier = ShipmentCarrier("MALCA_AMIT", Known.MALCA_AMIT)

        /** Professional Parcel Logistics. */
        @JvmField val PPL: ShipmentCarrier = ShipmentCarrier("PPL", Known.PPL)

        /** OSM Worldwide. */
        @JvmField
        val OSM_WORLDWIDE_SFTP: ShipmentCarrier =
            ShipmentCarrier("OSM_WORLDWIDE_SFTP", Known.OSM_WORLDWIDE_SFTP)

        /** ACI Logistix. */
        @JvmField
        val ACILOGISTIX: ShipmentCarrier = ShipmentCarrier("ACILOGISTIX", Known.ACILOGISTIX)

        /** Optima Courier. */
        @JvmField
        val OPTIMACOURIER: ShipmentCarrier = ShipmentCarrier("OPTIMACOURIER", Known.OPTIMACOURIER)

        /** Nova Poshta API. */
        @JvmField
        val NOVA_POSHTA_API: ShipmentCarrier =
            ShipmentCarrier("NOVA_POSHTA_API", Known.NOVA_POSHTA_API)

        /** Loggi. */
        @JvmField val LOGGI: ShipmentCarrier = ShipmentCarrier("LOGGI", Known.LOGGI)

        /** YiFan Express. */
        @JvmField val YIFAN: ShipmentCarrier = ShipmentCarrier("YIFAN", Known.YIFAN)

        /** My DynaLogic. */
        @JvmField
        val MYDYNALOGIC: ShipmentCarrier = ShipmentCarrier("MYDYNALOGIC", Known.MYDYNALOGIC)

        /** Morning Global. */
        @JvmField
        val MORNINGLOBAL: ShipmentCarrier = ShipmentCarrier("MORNINGLOBAL", Known.MORNINGLOBAL)

        /** Concise. */
        @JvmField
        val CONCISE_API: ShipmentCarrier = ShipmentCarrier("CONCISE_API", Known.CONCISE_API)

        /** Falcon Express. */
        @JvmField val FXTRAN: ShipmentCarrier = ShipmentCarrier("FXTRAN", Known.FXTRAN)

        /** Deliver Your Parcel. */
        @JvmField
        val DELIVERYOURPARCEL_ZA: ShipmentCarrier =
            ShipmentCarrier("DELIVERYOURPARCEL_ZA", Known.DELIVERYOURPARCEL_ZA)

        /** uParcel. */
        @JvmField val UPARCEL: ShipmentCarrier = ShipmentCarrier("UPARCEL", Known.UPARCEL)

        /** Mobi Logistica. */
        @JvmField val MOBI_BR: ShipmentCarrier = ShipmentCarrier("MOBI_BR", Known.MOBI_BR)

        /** T&W Delivery. */
        @JvmField
        val LOGINEXT_WEBHOOK: ShipmentCarrier =
            ShipmentCarrier("LOGINEXT_WEBHOOK", Known.LOGINEXT_WEBHOOK)

        /** EMS. */
        @JvmField val EMS: ShipmentCarrier = ShipmentCarrier("EMS", Known.EMS)

        /** Speedy. */
        @JvmField val SPEEDY: ShipmentCarrier = ShipmentCarrier("SPEEDY", Known.SPEEDY)

        /** Zoom. */
        @JvmField val ZOOM_RED: ShipmentCarrier = ShipmentCarrier("ZOOM_RED", Known.ZOOM_RED)

        /** Navlungo. */
        @JvmField val NAVLUNGO: ShipmentCarrier = ShipmentCarrier("NAVLUNGO", Known.NAVLUNGO)

        /** Castle Parcels. */
        @JvmField
        val CASTLEPARCELS: ShipmentCarrier = ShipmentCarrier("CASTLEPARCELS", Known.CASTLEPARCELS)

        /** Weee. */
        @JvmField val WEEE: ShipmentCarrier = ShipmentCarrier("WEEE", Known.WEEE)

        /** Packaly. */
        @JvmField val PACKALY: ShipmentCarrier = ShipmentCarrier("PACKALY", Known.PACKALY)

        /** Yunhuipost. */
        @JvmField val YUNHUIPOST: ShipmentCarrier = ShipmentCarrier("YUNHUIPOST", Known.YUNHUIPOST)

        /** YouParcel. */
        @JvmField val YOUPARCEL: ShipmentCarrier = ShipmentCarrier("YOUPARCEL", Known.YOUPARCEL)

        /** Leman. */
        @JvmField val LEMAN: ShipmentCarrier = ShipmentCarrier("LEMAN", Known.LEMAN)

        /** Moovin. */
        @JvmField val MOOVIN: ShipmentCarrier = ShipmentCarrier("MOOVIN", Known.MOOVIN)

        /** Urb-it. */
        @JvmField val URB_IT: ShipmentCarrier = ShipmentCarrier("URB_IT", Known.URB_IT)

        /** Multientrega. */
        @JvmField
        val MULTIENTREGAPANAMA: ShipmentCarrier =
            ShipmentCarrier("MULTIENTREGAPANAMA", Known.MULTIENTREGAPANAMA)

        /** Jusdasr. */
        @JvmField val JUSDASR: ShipmentCarrier = ShipmentCarrier("JUSDASR", Known.JUSDASR)

        /** Discount Post. */
        @JvmField
        val DISCOUNTPOST: ShipmentCarrier = ShipmentCarrier("DISCOUNTPOST", Known.DISCOUNTPOST)

        /** Rhenus Logistics UK. */
        @JvmField val RHENUS_UK: ShipmentCarrier = ShipmentCarrier("RHENUS_UK", Known.RHENUS_UK)

        /** Swiship JP. */
        @JvmField val SWISHIP_JP: ShipmentCarrier = ShipmentCarrier("SWISHIP_JP", Known.SWISHIP_JP)

        /** GLS USA. */
        @JvmField val GLS_US: ShipmentCarrier = ShipmentCarrier("GLS_US", Known.GLS_US)

        /** Southwestern Motor Transport. Inc. */
        @JvmField val SMTL: ShipmentCarrier = ShipmentCarrier("SMTL", Known.SMTL)

        /** Discount Post Emega. */
        @JvmField val EMEGA: ShipmentCarrier = ShipmentCarrier("EMEGA", Known.EMEGA)

        /** EXPRESSONE Slovenia. */
        @JvmField
        val EXPRESSONE_SV: ShipmentCarrier = ShipmentCarrier("EXPRESSONE_SV", Known.EXPRESSONE_SV)

        /** hepsiJET. */
        @JvmField val HEPSIJET: ShipmentCarrier = ShipmentCarrier("HEPSIJET", Known.HEPSIJET)

        /** Welivery. */
        @JvmField val WELIVERY: ShipmentCarrier = ShipmentCarrier("WELIVERY", Known.WELIVERY)

        /** Bringer Parcel Services. */
        @JvmField val BRINGER: ShipmentCarrier = ShipmentCarrier("BRINGER", Known.BRINGER)

        /** EasyRoutes. */
        @JvmField val EASYROUTES: ShipmentCarrier = ShipmentCarrier("EASYROUTES", Known.EASYROUTES)

        /** MRW. */
        @JvmField val MRW: ShipmentCarrier = ShipmentCarrier("MRW", Known.MRW)

        /** RPM. */
        @JvmField val RPM: ShipmentCarrier = ShipmentCarrier("RPM", Known.RPM)

        /** DPD Portugal. */
        @JvmField val DPD_PRT: ShipmentCarrier = ShipmentCarrier("DPD_PRT", Known.DPD_PRT)

        /** GLS Romania. */
        @JvmField
        val GLS_ROMANIA: ShipmentCarrier = ShipmentCarrier("GLS_ROMANIA", Known.GLS_ROMANIA)

        /** LM Parcel. */
        @JvmField val LMPARCEL: ShipmentCarrier = ShipmentCarrier("LMPARCEL", Known.LMPARCEL)

        /** GTA GSM. */
        @JvmField val GTAGSM: ShipmentCarrier = ShipmentCarrier("GTAGSM", Known.GTAGSM)

        /** DOMINO. */
        @JvmField val DOMINO: ShipmentCarrier = ShipmentCarrier("DOMINO", Known.DOMINO)

        /** eShipper. */
        @JvmField val ESHIPPER: ShipmentCarrier = ShipmentCarrier("ESHIPPER", Known.ESHIPPER)

        /** Transpak Inc.. */
        @JvmField val TRANSPAK: ShipmentCarrier = ShipmentCarrier("TRANSPAK", Known.TRANSPAK)

        /** Xindus. */
        @JvmField val XINDUS: ShipmentCarrier = ShipmentCarrier("XINDUS", Known.XINDUS)

        /** Aoyue. */
        @JvmField val AOYUE: ShipmentCarrier = ShipmentCarrier("AOYUE", Known.AOYUE)

        /** Easyparcel. */
        @JvmField val EASYPARCEL: ShipmentCarrier = ShipmentCarrier("EASYPARCEL", Known.EASYPARCEL)

        /** EXPRESSONE. */
        @JvmField val EXPRESSONE: ShipmentCarrier = ShipmentCarrier("EXPRESSONE", Known.EXPRESSONE)

        /** Sendeo Kargo. */
        @JvmField
        val SENDEO_KARGO: ShipmentCarrier = ShipmentCarrier("SENDEO_KARGO", Known.SENDEO_KARGO)

        /** Speedaf Express. */
        @JvmField val SPEEDAF: ShipmentCarrier = ShipmentCarrier("SPEEDAF", Known.SPEEDAF)

        /** eTower. */
        @JvmField val ETOWER: ShipmentCarrier = ShipmentCarrier("ETOWER", Known.ETOWER)

        /** GC Express. */
        @JvmField val GCX: ShipmentCarrier = ShipmentCarrier("GCX", Known.GCX)

        /** Ninjavan Vietnam. */
        @JvmField
        val NINJAVAN_VN: ShipmentCarrier = ShipmentCarrier("NINJAVAN_VN", Known.NINJAVAN_VN)

        /** Allegro. */
        @JvmField val ALLEGRO: ShipmentCarrier = ShipmentCarrier("ALLEGRO", Known.ALLEGRO)

        /** Jumppoint. */
        @JvmField val JUMPPOINT: ShipmentCarrier = ShipmentCarrier("JUMPPOINT", Known.JUMPPOINT)

        /** ShipGlobal. */
        @JvmField
        val SHIPGLOBAL_US: ShipmentCarrier = ShipmentCarrier("SHIPGLOBAL_US", Known.SHIPGLOBAL_US)

        /** Kinisi Transport Pty Ltd. */
        @JvmField val KINISI: ShipmentCarrier = ShipmentCarrier("KINISI", Known.KINISI)

        /** Oakh Harbour Freight Lines. */
        @JvmField val OAKH: ShipmentCarrier = ShipmentCarrier("OAKH", Known.OAKH)

        /** American West. */
        @JvmField val AWEST: ShipmentCarrier = ShipmentCarrier("AWEST", Known.AWEST)

        /** Barsan Global Lojistik. */
        @JvmField val BARSAN: ShipmentCarrier = ShipmentCarrier("BARSAN", Known.BARSAN)

        /** Energo Logistic. */
        @JvmField
        val ENERGOLOGISTIC: ShipmentCarrier =
            ShipmentCarrier("ENERGOLOGISTIC", Known.ENERGOLOGISTIC)

        /** Madrooex. */
        @JvmField val MADROOEX: ShipmentCarrier = ShipmentCarrier("MADROOEX", Known.MADROOEX)

        /** GoBolt. */
        @JvmField val GOBOLT: ShipmentCarrier = ShipmentCarrier("GOBOLT", Known.GOBOLT)

        /** Swiss Universal Express. */
        @JvmField
        val SWISS_UNIVERSAL_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("SWISS_UNIVERSAL_EXPRESS", Known.SWISS_UNIVERSAL_EXPRESS)

        /** IOR Direct Solutions. */
        @JvmField val IORDIRECT: ShipmentCarrier = ShipmentCarrier("IORDIRECT", Known.IORDIRECT)

        /** xmszm. */
        @JvmField val XMSZM: ShipmentCarrier = ShipmentCarrier("XMSZM", Known.XMSZM)

        /** GLS Hungary. */
        @JvmField val GLS_HUN: ShipmentCarrier = ShipmentCarrier("GLS_HUN", Known.GLS_HUN)

        /** Sendy Express. */
        @JvmField val SENDY: ShipmentCarrier = ShipmentCarrier("SENDY", Known.SENDY)

        /** Brauns Express. */
        @JvmField
        val BRAUNSEXPRESS: ShipmentCarrier = ShipmentCarrier("BRAUNSEXPRESS", Known.BRAUNSEXPRESS)

        /** Grand Slam Express. */
        @JvmField
        val GRANDSLAMEXPRESS: ShipmentCarrier =
            ShipmentCarrier("GRANDSLAMEXPRESS", Known.GRANDSLAMEXPRESS)

        /** XGS. */
        @JvmField val XGS: ShipmentCarrier = ShipmentCarrier("XGS", Known.XGS)

        /** OTS. */
        @JvmField val OTSCHILE: ShipmentCarrier = ShipmentCarrier("OTSCHILE", Known.OTSCHILE)

        /** Pack-Up. */
        @JvmField val PACK_UP: ShipmentCarrier = ShipmentCarrier("PACK_UP", Known.PACK_UP)

        /** Parcelstars. */
        @JvmField
        val PARCELSTARS: ShipmentCarrier = ShipmentCarrier("PARCELSTARS", Known.PARCELSTARS)

        /** Team Express Service LLC. */
        @JvmField
        val TEAMEXPRESSLLC: ShipmentCarrier =
            ShipmentCarrier("TEAMEXPRESSLLC", Known.TEAMEXPRESSLLC)

        /** Asyad Express. */
        @JvmField
        val ASYADEXPRESS: ShipmentCarrier = ShipmentCarrier("ASYADEXPRESS", Known.ASYADEXPRESS)

        /** TDN. */
        @JvmField val TDN: ShipmentCarrier = ShipmentCarrier("TDN", Known.TDN)

        /** Early Bird. */
        @JvmField val EARLYBIRD: ShipmentCarrier = ShipmentCarrier("EARLYBIRD", Known.EARLYBIRD)

        /** Cacesa. */
        @JvmField val CACESA: ShipmentCarrier = ShipmentCarrier("CACESA", Known.CACESA)

        /** Parceljet. */
        @JvmField val PARCELJET: ShipmentCarrier = ShipmentCarrier("PARCELJET", Known.PARCELJET)

        /** MNG Kargo. */
        @JvmField val MNG_KARGO: ShipmentCarrier = ShipmentCarrier("MNG_KARGO", Known.MNG_KARGO)

        /** Super Pac Line. */
        @JvmField
        val SUPERPACKLINE: ShipmentCarrier = ShipmentCarrier("SUPERPACKLINE", Known.SUPERPACKLINE)

        /** SpeedX. */
        @JvmField val SPEEDX: ShipmentCarrier = ShipmentCarrier("SPEEDX", Known.SPEEDX)

        /** Vesyl. */
        @JvmField val VESYL: ShipmentCarrier = ShipmentCarrier("VESYL", Known.VESYL)

        /** Sky King. */
        @JvmField val SKYKING: ShipmentCarrier = ShipmentCarrier("SKYKING", Known.SKYKING)

        /** DIR. */
        @JvmField
        val DIRMENSAJERIA: ShipmentCarrier = ShipmentCarrier("DIRMENSAJERIA", Known.DIRMENSAJERIA)

        /** Netlogix. */
        @JvmField
        val NETLOGIXGROUP: ShipmentCarrier = ShipmentCarrier("NETLOGIXGROUP", Known.NETLOGIXGROUP)

        /** ZYEX. */
        @JvmField val ZYOU: ShipmentCarrier = ShipmentCarrier("ZYOU", Known.ZYOU)

        /** Jawar. */
        @JvmField val JAWAR: ShipmentCarrier = ShipmentCarrier("JAWAR", Known.JAWAR)

        /** Associate Global Systems. */
        @JvmField val AGSYSTEMS: ShipmentCarrier = ShipmentCarrier("AGSYSTEMS", Known.AGSYSTEMS)

        /** GPS. */
        @JvmField val GPS: ShipmentCarrier = ShipmentCarrier("GPS", Known.GPS)

        /** PTT Kargo. */
        @JvmField val PTT_KARGO: ShipmentCarrier = ShipmentCarrier("PTT_KARGO", Known.PTT_KARGO)

        /** Maergo. */
        @JvmField val MAERGO: ShipmentCarrier = ShipmentCarrier("MAERGO", Known.MAERGO)

        /** AICS. */
        @JvmField
        val ARIHANTCOURIER: ShipmentCarrier =
            ShipmentCarrier("ARIHANTCOURIER", Known.ARIHANTCOURIER)

        /** VicTas Freight Express. */
        @JvmField val VTFE: ShipmentCarrier = ShipmentCarrier("VTFE", Known.VTFE)

        /** Yunant. */
        @JvmField val YUNANT: ShipmentCarrier = ShipmentCarrier("YUNANT", Known.YUNANT)

        /** Urbify. */
        @JvmField val URBIFY: ShipmentCarrier = ShipmentCarrier("URBIFY", Known.URBIFY)

        /** pack-man. */
        @JvmField val PACK_MAN: ShipmentCarrier = ShipmentCarrier("PACK_MAN", Known.PACK_MAN)

        /** LIEFERGRUN. */
        @JvmField val LIEFERGRUN: ShipmentCarrier = ShipmentCarrier("LIEFERGRUN", Known.LIEFERGRUN)

        /** Obibox. */
        @JvmField val OBIBOX: ShipmentCarrier = ShipmentCarrier("OBIBOX", Known.OBIBOX)

        /** Paikeda. */
        @JvmField val PAIKEDA: ShipmentCarrier = ShipmentCarrier("PAIKEDA", Known.PAIKEDA)

        /** Scotty. */
        @JvmField val SCOTTY: ShipmentCarrier = ShipmentCarrier("SCOTTY", Known.SCOTTY)

        /** Intelcom. */
        @JvmField
        val INTELCOM_CA: ShipmentCarrier = ShipmentCarrier("INTELCOM_CA", Known.INTELCOM_CA)

        /** swe. */
        @JvmField val SWE: ShipmentCarrier = ShipmentCarrier("SWE", Known.SWE)

        /** Asendia Global. */
        @JvmField val ASENDIA: ShipmentCarrier = ShipmentCarrier("ASENDIA", Known.ASENDIA)

        /** DPD Austria. */
        @JvmField val DPD_AT: ShipmentCarrier = ShipmentCarrier("DPD_AT", Known.DPD_AT)

        /** Relay. */
        @JvmField val RELAY: ShipmentCarrier = ShipmentCarrier("RELAY", Known.RELAY)

        /** ATA. */
        @JvmField val ATA: ShipmentCarrier = ShipmentCarrier("ATA", Known.ATA)

        /** SkyExpress Internationals. */
        @JvmField
        val SKYEXPRESS_INTERNATIONAL: ShipmentCarrier =
            ShipmentCarrier("SKYEXPRESS_INTERNATIONAL", Known.SKYEXPRESS_INTERNATIONAL)

        /** Surat Kargo. */
        @JvmField
        val SURAT_KARGO: ShipmentCarrier = ShipmentCarrier("SURAT_KARGO", Known.SURAT_KARGO)

        /** SG LINK. */
        @JvmField val SGLINK: ShipmentCarrier = ShipmentCarrier("SGLINK", Known.SGLINK)

        /** FleetOptics. */
        @JvmField
        val FLEETOPTICSINC: ShipmentCarrier =
            ShipmentCarrier("FLEETOPTICSINC", Known.FLEETOPTICSINC)

        /** shopline. */
        @JvmField val SHOPLINE: ShipmentCarrier = ShipmentCarrier("SHOPLINE", Known.SHOPLINE)

        /** PIGGYSHIP. */
        @JvmField val PIGGYSHIP: ShipmentCarrier = ShipmentCarrier("PIGGYSHIP", Known.PIGGYSHIP)

        /** LogoiX. */
        @JvmField val LOGOIX: ShipmentCarrier = ShipmentCarrier("LOGOIX", Known.LOGOIX)

        /** Kolay Gelsin. */
        @JvmField
        val KOLAY_GELSIN: ShipmentCarrier = ShipmentCarrier("KOLAY_GELSIN", Known.KOLAY_GELSIN)

        /** Associated Couriers. */
        @JvmField
        val ASSOCIATED_COURIERS: ShipmentCarrier =
            ShipmentCarrier("ASSOCIATED_COURIERS", Known.ASSOCIATED_COURIERS)

        /** ups-checker. */
        @JvmField
        val UPS_CHECKER: ShipmentCarrier = ShipmentCarrier("UPS_CHECKER", Known.UPS_CHECKER)

        /** Wineshipping. */
        @JvmField
        val WINESHIPPING: ShipmentCarrier = ShipmentCarrier("WINESHIPPING", Known.WINESHIPPING)

        /** Spedisci online. */
        @JvmField val SPEDISCI: ShipmentCarrier = ShipmentCarrier("SPEDISCI", Known.SPEDISCI)

        /** Fourkites. */
        @JvmField val FOURKITES: ShipmentCarrier = ShipmentCarrier("FOURKITES", Known.FOURKITES)

        /** Etonas. */
        @JvmField val ETONAS: ShipmentCarrier = ShipmentCarrier("ETONAS", Known.ETONAS)

        /** Fin Mile. */
        @JvmField val FINMILE: ShipmentCarrier = ShipmentCarrier("FINMILE", Known.FINMILE)

        /** Uniuni. */
        @JvmField val UNIUNI: ShipmentCarrier = ShipmentCarrier("UNIUNI", Known.UNIUNI)

        /** Rodonaves. */
        @JvmField val RODONAVES: ShipmentCarrier = ShipmentCarrier("RODONAVES", Known.RODONAVES)

        /** Inpost Italy. */
        @JvmField val INPOST_IT: ShipmentCarrier = ShipmentCarrier("INPOST_IT", Known.INPOST_IT)

        /** Tforce Freight. */
        @JvmField
        val TFORCE_FREIGHT: ShipmentCarrier =
            ShipmentCarrier("TFORCE_FREIGHT", Known.TFORCE_FREIGHT)

        /** Rich Mom. */
        @JvmField val RICHMOM: ShipmentCarrier = ShipmentCarrier("RICHMOM", Known.RICHMOM)

        /** Corriere Franco. */
        @JvmField val FRANCO: ShipmentCarrier = ShipmentCarrier("FRANCO", Known.FRANCO)

        /** Ecparcel. */
        @JvmField val ECPARCEL: ShipmentCarrier = ShipmentCarrier("ECPARCEL", Known.ECPARCEL)

        /** Fedex China. */
        @JvmField
        val FEDEX_CHINA: ShipmentCarrier = ShipmentCarrier("FEDEX_CHINA", Known.FEDEX_CHINA)

        /** Gofo Express. */
        @JvmField
        val GOFO_EXPRESS: ShipmentCarrier = ShipmentCarrier("GOFO_EXPRESS", Known.GOFO_EXPRESS)

        /** Shipbob. */
        @JvmField val SHIPBOB: ShipmentCarrier = ShipmentCarrier("SHIPBOB", Known.SHIPBOB)

        /** Jersey Post Group. */
        @JvmField
        val JERSEYPOST_ATLAS: ShipmentCarrier =
            ShipmentCarrier("JERSEYPOST_ATLAS", Known.JERSEYPOST_ATLAS)

        /** Coretrails. */
        @JvmField val CORETRAILS: ShipmentCarrier = ShipmentCarrier("CORETRAILS", Known.CORETRAILS)

        /** Rhenus Logistics Italy. */
        @JvmField
        val RHENUS_ITALY: ShipmentCarrier = ShipmentCarrier("RHENUS_ITALY", Known.RHENUS_ITALY)

        /** Jadlog. */
        @JvmField val JADLOG: ShipmentCarrier = ShipmentCarrier("JADLOG", Known.JADLOG)

        /** Jitsu. */
        @JvmField val JITSU: ShipmentCarrier = ShipmentCarrier("JITSU", Known.JITSU)

        /** Yanwen Express. */
        @JvmField
        val YANWEN_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("YANWEN_EXPRESS", Known.YANWEN_EXPRESS)

        /** Dashlink. */
        @JvmField val DASHLINK: ShipmentCarrier = ShipmentCarrier("DASHLINK", Known.DASHLINK)

        /** Seino Super Express. */
        @JvmField
        val SEINO_SUPER_EXPRESS: ShipmentCarrier =
            ShipmentCarrier("SEINO_SUPER_EXPRESS", Known.SEINO_SUPER_EXPRESS)

        /** Floship. */
        @JvmField val FLOSHIP: ShipmentCarrier = ShipmentCarrier("FLOSHIP", Known.FLOSHIP)

        /** Metro Supply Chain. */
        @JvmField val METROSCG: ShipmentCarrier = ShipmentCarrier("METROSCG", Known.METROSCG)

        /** Sendparcel. */
        @JvmField val SENDPARCEL: ShipmentCarrier = ShipmentCarrier("SENDPARCEL", Known.SENDPARCEL)

        /** P2p. */
        @JvmField val P2_P: ShipmentCarrier = ShipmentCarrier("P2P", Known.P2_P)

        /** Cn Express. */
        @JvmField val CN_EXPRESS: ShipmentCarrier = ShipmentCarrier("CN_EXPRESS", Known.CN_EXPRESS)

        /** Cirro Track. */
        @JvmField val CIRROTRACK: ShipmentCarrier = ShipmentCarrier("CIRROTRACK", Known.CIRROTRACK)

        /** Land Logistics. */
        @JvmField
        val LAND_LOGISTICS: ShipmentCarrier =
            ShipmentCarrier("LAND_LOGISTICS", Known.LAND_LOGISTICS)

        /** Veho. */
        @JvmField val VEHO: ShipmentCarrier = ShipmentCarrier("VEHO", Known.VEHO)

        /** Medline. */
        @JvmField val MEDLINE: ShipmentCarrier = ShipmentCarrier("MEDLINE", Known.MEDLINE)

        /** Vdtrack. */
        @JvmField val VDTRACK: ShipmentCarrier = ShipmentCarrier("VDTRACK", Known.VDTRACK)

        /** Sino Scm. */
        @JvmField val SINO_SCM: ShipmentCarrier = ShipmentCarrier("SINO_SCM", Known.SINO_SCM)

        /** 3pe Express. */
        @JvmField
        val _3_PE_EXPRESS: ShipmentCarrier = ShipmentCarrier("3PE_EXPRESS", Known._3_PE_EXPRESS)

        /** Swiftx. */
        @JvmField val SWIFTX: ShipmentCarrier = ShipmentCarrier("SWIFTX", Known.SWIFTX)

        /** Sfyd Express. */
        @JvmField
        val SFYDEXPRESS: ShipmentCarrier = ShipmentCarrier("SFYDEXPRESS", Known.SFYDEXPRESS)

        /** Toptrans. */
        @JvmField val TOPTRANS: ShipmentCarrier = ShipmentCarrier("TOPTRANS", Known.TOPTRANS)

        private val KNOWN: Map<String, ShipmentCarrier> =
            listOf(
                    DPD_RU,
                    BG_BULGARIAN_POST,
                    KR_KOREA_POST,
                    ZA_COURIERIT,
                    FR_EXAPAQ,
                    ARE_EMIRATES_POST,
                    GAC,
                    GEIS,
                    SF_EX,
                    PAGO,
                    MYHERMES,
                    DIAMOND_EUROGISTICS,
                    CORPORATECOURIERS_WEBHOOK,
                    BOND,
                    OMNIPARCEL,
                    SK_POSTA,
                    PUROLATOR,
                    FETCHR_WEBHOOK,
                    THEDELIVERYGROUP,
                    CELLO_SQUARE,
                    TARRIVE,
                    COLLIVERY,
                    MAINFREIGHT,
                    IND_FIRSTFLIGHT,
                    ACSWORLDWIDE,
                    AMSTAN,
                    OKAYPARCEL,
                    ENVIALIA_REFERENCE,
                    SEUR_ES,
                    CONTINENTAL,
                    FDSEXPRESS,
                    AMAZON_FBA_SWISHIP,
                    WYNGS,
                    DHL_ACTIVE_TRACING,
                    ZYLLEM,
                    RUSTON,
                    XPOST,
                    CORREOS_ES,
                    DHL_FR,
                    PAN_ASIA,
                    BRT_IT,
                    SRE_KOREA,
                    SPEEDEE,
                    TNT_UK,
                    VENIPAK,
                    SHREENANDANCOURIER,
                    CROSHOT,
                    NIPOST_NG,
                    EPST_GLBL,
                    NEWGISTICS,
                    POST_SLOVENIA,
                    JERSEY_POST,
                    BOMBINOEXP,
                    WMG,
                    XQ_EXPRESS,
                    FURDECO,
                    LHT_EXPRESS,
                    SOUTH_AFRICAN_POST_OFFICE,
                    SPOTON,
                    DIMERCO,
                    CYPRUS_POST_CYP,
                    ABCUSTOM,
                    IND_DELIVREE,
                    CN_BESTEXPRESS,
                    DX_SFTP,
                    PICKUPP_MYS,
                    FMX,
                    HELLMANN,
                    SHIP_IT_ASIA,
                    KERRY_ECOMMERCE,
                    FRETERAPIDO,
                    PITNEY_BOWES,
                    XPRESSEN_DK,
                    SEUR_SP_API,
                    DELIVERYONTIME,
                    JINSUNG,
                    TRANS_KARGO,
                    SWISHIP_DE,
                    IVOY_WEBHOOK,
                    AIRMEE_WEBHOOK,
                    DHL_BENELUX,
                    FIRSTMILE,
                    FASTWAY_IR,
                    HH_EXP,
                    MYS_MYPOST_ONLINE,
                    TNT_NL,
                    TIPSA,
                    TAQBIN_MY,
                    KGMHUB,
                    INTEXPRESS,
                    OVERSE_EXP,
                    ONECLICK,
                    ROADRUNNER_FREIGHT,
                    GLS_CROTIA,
                    MRW_FTP,
                    BLUEX,
                    DYLT,
                    DPD_IR,
                    SIN_GLBL,
                    TUFFNELLS_REFERENCE,
                    CJPACKET,
                    MILKMAN,
                    ASIGNA,
                    ONEWORLDEXPRESS,
                    ROYAL_MAIL,
                    VIA_EXPRESS,
                    TIGFREIGHT,
                    ZTO_EXPRESS,
                    TWO_GO,
                    IML,
                    INTEL_VALLEY,
                    EFS,
                    UK_UK_MAIL,
                    RAM,
                    ALLIEDEXPRESS,
                    APC_OVERNIGHT,
                    SHIPPIT,
                    TFM,
                    M_XPRESS,
                    HDB_BOX,
                    CLEVY_LINKS,
                    IBEONE,
                    FIEGE_NL,
                    KWE_GLOBAL,
                    CTC_EXPRESS,
                    AMAZON,
                    MORE_LINK,
                    JX,
                    EASY_MAIL,
                    ADUIEPYLE,
                    GB_PANTHER,
                    EXPRESSSALE,
                    SG_DETRACK,
                    TRUNKRS_WEBHOOK,
                    MATDESPATCH,
                    DICOM,
                    MBW,
                    KHM_CAMBODIA_POST,
                    SINOTRANS,
                    BRT_IT_PARCELID,
                    DHL_SUPPLY_CHAIN,
                    DHL_PL,
                    TOPYOU,
                    PALEXPRESS,
                    DHL_SG,
                    CN_WEDO,
                    FULFILLME,
                    DPD_DELISTRACK,
                    UPS_REFERENCE,
                    CARIBOU,
                    LOCUS_WEBHOOK,
                    DSV,
                    P2_P_TRC,
                    DIRECTPARCELS,
                    NOVA_POSHTA_INT,
                    FEDEX_POLAND,
                    CN_JCEX,
                    FAR_INTERNATIONAL,
                    IDEXPRESS,
                    GANGBAO,
                    NEWAY,
                    POSTNL_INT_3_S,
                    RPX_ID,
                    DESIGNERTRANSPORT_WEBHOOK,
                    GLS_SLOVEN,
                    PARCELLED_IN,
                    GSI_EXPRESS,
                    CON_WAY,
                    BROUWER_TRANSPORT,
                    CPEX,
                    ISRAEL_POST,
                    DTDC_IN,
                    PTT_POST,
                    XDE_WEBHOOK,
                    TOLOS,
                    GIAO_HANG,
                    GEODIS_ESPACE,
                    MAGYAR_HU,
                    DOORDASH_WEBHOOK,
                    TIKI_ID,
                    CJ_HK_INTERNATIONAL,
                    STAR_TRACK_EXPRESS,
                    HELTHJEM,
                    SFB2_C,
                    FREIGHTQUOTE,
                    LANDMARK_GLOBAL_REFERENCE,
                    PARCEL2_GO,
                    DELNEXT,
                    RCL,
                    CGS_EXPRESS,
                    HK_POST,
                    SAP_EXPRESS,
                    PARCELPOST_SG,
                    HERMES,
                    IND_SAFEEXPRESS,
                    TOPHATTEREXPRESS,
                    MGLOBAL,
                    AVERITT,
                    LEADER,
                    _2_EBOX,
                    SG_SPEEDPOST,
                    DBSCHENKER_SE,
                    ISR_POST_DOMESTIC,
                    BESTWAYPARCEL,
                    ASENDIA_DE,
                    NIGHTLINE_UK,
                    TAQBIN_SG,
                    TCK_EXPRESS,
                    ENDEAVOUR_DELIVERY,
                    NANJINGWOYUAN,
                    HEPPNER_FR,
                    EMPS_CN,
                    FONSEN,
                    PICKRR,
                    APC_OVERNIGHT_CONNUM,
                    STAR_TRACK_NEXT_FLIGHT,
                    DAJIN,
                    UPS_FREIGHT,
                    POSTA_PLUS,
                    CEVA,
                    ANSERX,
                    JS_EXPRESS,
                    PADTF,
                    UPS_MAIL_INNOVATIONS,
                    SYPOST,
                    AMAZON_SHIP_MCF,
                    YUSEN,
                    BRING,
                    SDA_IT,
                    GBA,
                    NEWEGGEXPRESS,
                    SPEEDCOURIERS_GR,
                    FORRUN,
                    PICKUP,
                    ECMS,
                    INTELIPOST,
                    FLASHEXPRESS,
                    CN_STO,
                    SEKO_SFTP,
                    HOME_DELIVERY_SOLUTIONS,
                    DPD_HGRY,
                    KERRYTTC_VN,
                    JOYING_BOX,
                    TOTAL_EXPRESS,
                    ZJS_EXPRESS,
                    STARKEN,
                    DEMANDSHIP,
                    CN_DPEX,
                    AUPOST_CN,
                    LOGISTERS,
                    GOGLOBALPOST,
                    GLS_CZ,
                    PAACK_WEBHOOK,
                    GRAB_WEBHOOK,
                    PARCELPOINT,
                    ICUMULUS,
                    DAIGLOBALTRACK,
                    GLOBAL_IPARCEL,
                    YURTICI_KARGO,
                    CN_PAYPAL_PACKAGE,
                    PARCEL_2_POST,
                    GLS_IT,
                    PIL_LOGISTICS,
                    HEPPNER,
                    GENERAL_OVERNIGHT,
                    HAPPY2_POINT,
                    CHITCHATS,
                    SMOOTH,
                    CLE_LOGISTICS,
                    FIEGE,
                    MX_CARGO,
                    ZIINGFINALMILE,
                    DAYTON_FREIGHT,
                    TCS,
                    AEX,
                    HERMES_DE,
                    ROUTIFIC_WEBHOOK,
                    GLOBAVEND,
                    CJ_LOGISTICS,
                    PALLET_NETWORK,
                    RAF_PH,
                    UK_XDP,
                    PAPER_EXPRESS,
                    LA_POSTE_SUIVI,
                    PAQUETEXPRESS,
                    LIEFERY,
                    STRECK_TRANSPORT,
                    PONY_EXPRESS,
                    ALWAYS_EXPRESS,
                    GBS_BROKER,
                    CITYLINK_MY,
                    ALLJOY,
                    YODEL,
                    YODEL_DIR,
                    STONE3_PL,
                    PARCELPAL_WEBHOOK,
                    DHL_ECOMERCE_ASA,
                    SIMPLYPOST,
                    KY_EXPRESS,
                    SHENZHEN,
                    US_LASERSHIP,
                    UC_EXPRE,
                    DIDADI,
                    CJ_KR,
                    DBSCHENKER_B2_B,
                    MXE,
                    CAE_DELIVERS,
                    PFCEXPRESS,
                    WHISTL,
                    WEPOST,
                    DHL_PARCEL_ES,
                    DDEXPRESS,
                    ARAMEX_AU,
                    BNEED,
                    HK_TGX,
                    LATVIJAS_PASTS,
                    VIAEUROPE,
                    CORREO_UY,
                    CHRONOPOST_FR,
                    J_NET,
                    _6_LS,
                    BLR_BELPOST,
                    BIRDSYSTEM,
                    DOBROPOST,
                    WAHANA_ID,
                    WEASHIP,
                    SONICTL,
                    KWT,
                    AFLLOG_FTP,
                    SKYNET_WORLDWIDE,
                    NOVA_POSHTA,
                    SEINO,
                    SZENDEX,
                    BPOST_INT,
                    DBSCHENKER_SV,
                    AO_DEUTSCHLAND,
                    EU_FLEET_SOLUTIONS,
                    PCFCORP,
                    LINKBRIDGE,
                    PRIMAMULTICIPTA,
                    COUREX,
                    ZAJIL_EXPRESS,
                    COLLECTCO,
                    JTEXPRESS,
                    FEDEX_UK,
                    USHIP,
                    PIXSELL,
                    SHIPTOR,
                    CDEK,
                    VNM_VIETTELPOST,
                    CJ_CENTURY,
                    GSO,
                    VIWO,
                    SKYBOX,
                    KERRYTJ,
                    NTLOGISTICS_VN,
                    SDH_SCM,
                    ZINC,
                    DPE_SOUTH_AFRC,
                    CESKA_CZ,
                    ACS_GR,
                    DEALERSEND,
                    JOCOM,
                    CSE,
                    TFORCE_FINALMILE,
                    SHIP_GATE,
                    SHIPTER,
                    NATIONAL_SAMEDAY,
                    YUNEXPRESS,
                    CAINIAO,
                    DMS_MATRIX,
                    DIRECTLOG,
                    ASENDIA_US,
                    _3_JMSLOGISTICS,
                    LICCARDI_EXPRESS,
                    SKY_POSTAL,
                    CNWANGTONG,
                    POSTNORD_LOGISTICS_DK,
                    LOGISTIKA,
                    CELERITAS,
                    PRESSIODE,
                    SHREE_MARUTI,
                    LOGISTICSWORLDWIDE_HK,
                    EFEX,
                    LOTTE,
                    LONESTAR,
                    APRISAEXPRESS,
                    BEL_RS,
                    OSM_WORLDWIDE,
                    WESTGATE_GL,
                    FASTRACK,
                    DTD_EXPR,
                    ALFATREX,
                    PROMEDDELIVERY,
                    THABIT_LOGISTICS,
                    HCT_LOGISTICS,
                    CARRY_FLAP,
                    US_OLD_DOMINION,
                    ANICAM_BOX,
                    WANBEXPRESS,
                    AN_POST,
                    DPD_LOCAL,
                    STALLIONEXPRESS,
                    RAIDEREX,
                    SHOPFANS,
                    KYUNGDONG_PARCEL,
                    CHAMPION_LOGISTICS,
                    PICKUPP_SGP,
                    MORNING_EXPRESS,
                    NACEX,
                    THENILE_WEBHOOK,
                    HOLISOL,
                    LBCEXPRESS_FTP,
                    KURASI,
                    USF_REDDAWAY,
                    APG,
                    CN_BOXC,
                    ECOSCOOTING,
                    MAINWAY,
                    PAPERFLY,
                    HOUNDEXPRESS,
                    BOX_BERRY,
                    EP_BOX,
                    PLUS_LOG_UK,
                    FULFILLA,
                    ASE,
                    MAIL_PLUS,
                    XPO_LOGISTICS,
                    WNDIRECT,
                    CLOUDWISH_ASIA,
                    ZELERIS,
                    GIO_EXPRESS,
                    OCS_WORLDWIDE,
                    ARK_LOGISTICS,
                    AQUILINE,
                    PILOT_FREIGHT,
                    QWINTRY,
                    DANSKE_FRAGT,
                    CARRIERS,
                    AIR_CANADA_GLOBAL,
                    PRESIDENT_TRANS,
                    STEPFORWARDFS,
                    SKYNET_UK,
                    PITTOHIO,
                    CORREOS_EXPRESS,
                    RL_US,
                    DESTINY,
                    UK_YODEL,
                    COMET_TECH,
                    DHL_PARCEL_RU,
                    TNT_REFR,
                    SHREE_ANJANI_COURIER,
                    MIKROPAKKET_BE,
                    ETS_EXPRESS,
                    COLIS_PRIVE,
                    CN_YUNDA,
                    AAA_COOPER,
                    ROCKET_PARCEL,
                    _360_LION,
                    PANDU,
                    PROFESSIONAL_COURIERS,
                    FLYTEXPRESS,
                    LOGISTICSWORLDWIDE_MY,
                    CORREOS_DE_ESPANA,
                    IMX,
                    FOUR_PX_EXPRESS,
                    XPRESSBEES,
                    PICKUPP_VNM,
                    STARTRACK_EXPRESS,
                    FR_COLISSIMO,
                    NACEX_SPAIN_REFERENCE,
                    DHL_SUPPLY_CHAIN_AU,
                    ESHIPPING,
                    SHREETIRUPATI,
                    HX_EXPRESS,
                    INDOPAKET,
                    CN_17_POST,
                    K1_EXPRESS,
                    CJ_GLS,
                    MYS_GDEX,
                    NATIONEX,
                    ANJUN,
                    FARGOOD,
                    SMG_EXPRESS,
                    RZYEXPRESS,
                    SEFL,
                    TNT_CLICK_IT,
                    HDB,
                    HIPSHIPPER,
                    RPXLOGISTICS,
                    KUEHNE,
                    IT_NEXIVE,
                    PTS,
                    SWISS_POST_FTP,
                    FASTRK_SERV,
                    _4_72,
                    US_YRC,
                    POSTNL_INTL_3_S,
                    ELIAN_POST,
                    CUBYN,
                    SAU_SAUDI_POST,
                    ABXEXPRESS_MY,
                    HUAHAN_EXPRESS,
                    ZES_EXPRESS,
                    ZEPTO_EXPRESS,
                    SKYNET_ZA,
                    ZEEK_2_DOOR,
                    BLINKLASTMILE,
                    POSTA_UKR,
                    CHROBINSON,
                    CN_POST56,
                    COURANT_PLUS,
                    SCUDEX_EXPRESS,
                    SHIPENTEGRA,
                    B_TWO_C_EUROPE,
                    COPE,
                    IND_GATI,
                    CN_WISHPOST,
                    NACEX_ES,
                    TAQBIN_HK,
                    GLOBALTRANZ,
                    HKD,
                    BJSHOMEDELIVERY,
                    OMNIVA,
                    SUTTON,
                    PANTHER_REFERENCE,
                    SFCSERVICE,
                    LTL,
                    PARKNPARCEL,
                    SPRING_GDS,
                    ECEXPRESS,
                    INTERPARCEL_AU,
                    AGILITY,
                    XL_EXPRESS,
                    ADERONLINE,
                    DIRECTCOURIERS,
                    PLANZER,
                    SENDING,
                    NINJAVAN_WB,
                    NATIONWIDE_MY,
                    SENDIT,
                    GB_ARROW,
                    IND_GOJAVAS,
                    KPOST,
                    DHL_FREIGHT,
                    BLUECARE,
                    JINDOUYUN,
                    TRACKON,
                    GB_TUFFNELLS,
                    TRUMPCARD,
                    ETOTAL,
                    SFPLUS_WEBHOOK,
                    SEKOLOGISTICS,
                    HERMES_2_MANN_HANDLING,
                    DPD_LOCAL_REF,
                    UDS,
                    ZA_SPECIALISED_FREIGHT,
                    THA_KERRY,
                    PRT_INT_SEUR,
                    BRA_CORREIOS,
                    NZ_NZ_POST,
                    CN_EQUICK,
                    MYS_EMS,
                    GB_NORSK,
                    ESP_MRW,
                    ESP_PACKLINK,
                    KANGAROO_MY,
                    RPX,
                    XDP_UK_REFERENCE,
                    NINJAVAN_MY,
                    ADICIONAL,
                    ROADBULL,
                    YAKIT,
                    MAILAMERICAS,
                    MIKROPAKKET,
                    DYNALOGIC,
                    DHL_ES,
                    DHL_PARCEL_NL,
                    DHL_GLOBAL_MAIL_ASIA,
                    DAWN_WING,
                    GENIKI_GR,
                    HERMESWORLD_UK,
                    ALPHAFAST,
                    BUYLOGIC,
                    EKART,
                    MEX_SENDA,
                    SFC_LOGISTICS,
                    POST_SERBIA,
                    IND_DELHIVERY,
                    DE_DPD_DELISTRACK,
                    RPD2_MAN,
                    CN_SF_EXPRESS,
                    YANWEN,
                    MYS_SKYNET,
                    CORREOS_DE_MEXICO,
                    CBL_LOGISTICA,
                    MEX_ESTAFETA,
                    AU_AUSTRIAN_POST,
                    RINCOS,
                    NLD_DHL,
                    RUSSIAN_POST,
                    COURIERS_PLEASE,
                    POSTNORD_LOGISTICS,
                    FEDEX,
                    DPE_EXPRESS,
                    DPD,
                    ADSONE,
                    IDN_JNE,
                    THECOURIERGUY,
                    CNEXPS,
                    PRT_CHRONOPOST,
                    LANDMARK_GLOBAL,
                    IT_DHL_ECOMMERCE,
                    ESP_NACEX,
                    PRT_CTT,
                    BE_KIALA,
                    ASENDIA_UK,
                    GLOBAL_TNT,
                    POSTUR_IS,
                    EPARCEL_KR,
                    INPOST_PACZKOMATY,
                    IT_POSTE_ITALIA,
                    BE_BPOST,
                    PL_POCZTA_POLSKA,
                    MYS_MYS_POST,
                    SG_SG_POST,
                    THA_THAILAND_POST,
                    LEXSHIP,
                    FASTWAY_NZ,
                    DHL_AU,
                    COSTMETICSNOW,
                    PFLOGISTICS,
                    LOOMIS_EXPRESS,
                    GLS_ITALY,
                    LINE,
                    GEL_EXPRESS,
                    HUODULL,
                    NINJAVAN_SG,
                    JANIO,
                    AO_COURIER,
                    BRT_IT_SENDER_REF,
                    SAILPOST,
                    LALAMOVE,
                    NEWZEALAND_COURIERS,
                    ETOMARS,
                    VIRTRANSPORT,
                    WIZMO,
                    PALLETWAYS,
                    I_DIKA,
                    CFL_LOGISTICS,
                    GEMWORLDWIDE,
                    GLOBAL_EXPRESS,
                    LOGISTYX_TRANSGROUP,
                    WESTBANK_COURIER,
                    ARCO_SPEDIZIONI,
                    YDH_EXPRESS,
                    PARCELINKLOGISTICS,
                    CNDEXPRESS,
                    NOX_NIGHT_TIME_EXPRESS,
                    AERONET,
                    LTIANEXP,
                    INTEGRA2_FTP,
                    PARCELONE,
                    NOX_NACHTEXPRESS,
                    CN_CHINA_POST_EMS,
                    CHUKOU1,
                    GLS_SLOV,
                    ORANGE_DS,
                    JOOM_LOGIS,
                    AUS_STARTRACK,
                    DHL,
                    GB_APC,
                    BONDSCOURIERS,
                    JPN_JAPAN_POST,
                    USPS,
                    WINIT,
                    ARG_OCA,
                    TW_TAIWAN_POST,
                    DMM_NETWORK,
                    TNT,
                    BH_POSTA,
                    SWE_POSTNORD,
                    CA_CANADA_POST,
                    WISELOADS,
                    ASENDIA_HK,
                    NLD_GLS,
                    MEX_REDPACK,
                    JET_SHIP,
                    DE_DHL_EXPRESS,
                    NINJAVAN_THAI,
                    RABEN_GROUP,
                    ESP_ASM,
                    HRV_HRVATSKA,
                    GLOBAL_ESTES,
                    LTU_LIETUVOS,
                    BEL_DHL,
                    AU_AU_POST,
                    SPEEDEXCOURIER,
                    FR_COLIS,
                    ARAMEX,
                    DPEX,
                    MYS_AIRPAK,
                    CUCKOOEXPRESS,
                    DPD_POLAND,
                    NLD_POSTNL,
                    NIM_EXPRESS,
                    QUANTIUM,
                    SENDLE,
                    ESP_REDUR,
                    MATKAHUOLTO,
                    CPACKET,
                    POSTI,
                    HUNTER_EXPRESS,
                    CHOIR_EXP,
                    LEGION_EXPRESS,
                    AUSTRIAN_POST_EXPRESS,
                    GRUPO,
                    POSTA_RO,
                    INTERPARCEL_UK,
                    GLOBAL_ABF,
                    POSTEN_NORGE,
                    XPERT_DELIVERY,
                    DHL_REFR,
                    DHL_HK,
                    SKYNET_UAE,
                    GOJEK,
                    YODEL_INTNL,
                    JANCO,
                    YTO,
                    WISE_EXPRESS,
                    JTEXPRESS_VN,
                    FEDEX_INTL_MLSERV,
                    VAMOX,
                    AMS_GRP,
                    DHL_JP,
                    HRPARCEL,
                    GESWL,
                    BLUESTAR,
                    CDEK_TR,
                    DESCARTES,
                    DELTEC_UK,
                    DTDC_EXPRESS,
                    TOURLINE,
                    BH_WORLDWIDE,
                    OCS,
                    YINGNUO_LOGISTICS,
                    UPS,
                    TOLL,
                    PRT_SEUR,
                    DTDC_AU,
                    THA_DYNAMIC_LOGISTICS,
                    UBI_LOGISTICS,
                    FEDEX_CROSSBORDER,
                    A1_POST,
                    TAZMANIAN_FREIGHT,
                    CJ_INT_MY,
                    SAIA_FREIGHT,
                    SG_QXPRESS,
                    NHANS_SOLUTIONS,
                    DPD_FR,
                    COORDINADORA,
                    ANDREANI,
                    DOORA,
                    INTERPARCEL_NZ,
                    PHL_JAMEXPRESS,
                    BEL_BELGIUM_POST,
                    US_APC,
                    IDN_POS,
                    FR_MONDIAL,
                    DE_DHL,
                    HK_RPX,
                    DHL_PIECEID,
                    VNPOST_EMS,
                    RRDONNELLEY,
                    DPD_DE,
                    DELCART_IN,
                    IMEXGLOBALSOLUTIONS,
                    ACOMMERCE,
                    EURODIS,
                    CANPAR,
                    GLS,
                    IND_ECOM,
                    ESP_ENVIALIA,
                    DHL_UK,
                    SMSA_EXPRESS,
                    TNT_FR,
                    DEX_I,
                    BUDBEE_WEBHOOK,
                    COPA_COURIER,
                    VNM_VIETNAM_POST,
                    DPD_HK,
                    TOLL_NZ,
                    ECHO,
                    FEDEX_FR,
                    BORDEREXPRESS,
                    MAILPLUS_JPN,
                    TNT_UK_REFR,
                    KEC,
                    DPD_RO,
                    TNT_JP,
                    TH_CJ,
                    EC_CN,
                    FASTWAY_UK,
                    FASTWAY_US,
                    GLS_DE,
                    GLS_ES,
                    GLS_FR,
                    MONDIAL_BE,
                    SGT_IT,
                    TNT_CN,
                    TNT_DE,
                    TNT_ES,
                    TNT_PL,
                    PARCELFORCE,
                    SWISS_POST,
                    TOLL_IPEC,
                    AIR_21,
                    AIRSPEED,
                    BERT,
                    BLUEDART,
                    COLLECTPLUS,
                    COURIERPLUS,
                    COURIER_POST,
                    DHL_GLOBAL_MAIL,
                    DPD_UK,
                    DELTEC_DE,
                    DEUTSCHE_DE,
                    DOTZOT,
                    ELTA_GR,
                    EMS_CN,
                    ECARGO,
                    ENSENDA,
                    FERCAM_IT,
                    FASTWAY_ZA,
                    FASTWAY_AU,
                    FIRST_LOGISITCS,
                    GEODIS,
                    GLOBEGISTICS,
                    GREYHOUND,
                    JETSHIP_MY,
                    LION_PARCEL,
                    AEROFLASH,
                    ONTRAC,
                    SAGAWA,
                    SIODEMKA,
                    STARTRACK,
                    TNT_AU,
                    TNT_IT,
                    TRANSMISSION,
                    YAMATO,
                    DHL_IT,
                    DHL_AT,
                    LOGISTICSWORLDWIDE_KR,
                    GLS_SPAIN,
                    AMAZON_UK_API,
                    DPD_FR_REFERENCE,
                    DHLPARCEL_UK,
                    MEGASAVE,
                    QUALITYPOST,
                    IDS_LOGISTICS,
                    JOYINGBOX,
                    PANTHER_ORDER_NUMBER,
                    WATKINS_SHEPARD,
                    FASTTRACK,
                    UP_EXPRESS,
                    ELOGISTICA,
                    ECOURIER,
                    CJ_PHILIPPINES,
                    SPEEDEX,
                    ORANGECONNEX,
                    TECOR,
                    SAEE,
                    GLS_ITALY_FTP,
                    DELIVERE,
                    YYCOM,
                    ADICIONAL_PT,
                    DKSH,
                    NIPPON_EXPRESS_FTP,
                    GOLS,
                    FUJEXP,
                    QTRACK,
                    OMLOGISTICS_API,
                    GDPHARM,
                    MISUMI_CN,
                    AIR_CANADA,
                    CITY56_WEBHOOK,
                    SAGAWA_API,
                    KEDAEX,
                    PGEON_API,
                    WEWORLDEXPRESS,
                    JT_LOGISTICS,
                    TRUSK,
                    VIAXPRESS,
                    DHL_SUPPLYCHAIN_ID,
                    ZUELLIGPHARMA_SFTP,
                    MEEST,
                    TOLL_PRIORITY,
                    MOTHERSHIP_API,
                    CAPITAL,
                    EUROPAKET_API,
                    HFD,
                    TOURLINE_REFERENCE,
                    GIO_ECOURIER,
                    CN_LOGISTICS,
                    PANDION,
                    BPOST_API,
                    PASSPORTSHIPPING,
                    PAKAJO,
                    DACHSER,
                    YUSEN_SFTP,
                    SHYPLITE,
                    XYY,
                    MWD,
                    FAXECARGO,
                    MAZET,
                    FIRST_LOGISTICS_API,
                    SPRINT_PACK,
                    HERMES_DE_FTP,
                    CONCISE,
                    KERRY_EXPRESS_TW_API,
                    EWE,
                    FASTDESPATCH,
                    ABCUSTOM_SFTP,
                    CHAZKI,
                    SHIPPIE,
                    GEODIS_API,
                    NAQEL_EXPRESS,
                    PAPA_WEBHOOK,
                    FORWARDAIR,
                    DIALOGO_LOGISTICA_API,
                    LALAMOVE_API,
                    TOMYDOOR,
                    KRONOS_WEBHOOK,
                    JTCARGO,
                    T_CAT,
                    CONCISE_WEBHOOK,
                    TELEPORT_WEBHOOK,
                    CUSTOMCO_API,
                    SPX_TH,
                    BOLLORE_LOGISTICS,
                    CLICKLINK_SFTP,
                    M3_LOGISTICS,
                    VNPOST_API,
                    AXLEHIRE_FTP,
                    SHADOWFAX,
                    MYHERMES_UK_API,
                    DAIICHI,
                    MENSAJEROSURBANOS_API,
                    POLARSPEED,
                    IDEXPRESS_ID,
                    PAYO,
                    WHISTL_SFTP,
                    INTEX_DE,
                    TRANS2_U,
                    PRODUCTCAREGROUP_SFTP,
                    BIGSMART,
                    EXPEDITORS_API_REF,
                    AITWORLDWIDE_API,
                    WORLDCOURIER,
                    QUIQUP,
                    AGEDISS_SFTP,
                    ANDREANI_API,
                    CRLEXPRESS,
                    SMARTCAT,
                    CROSSFLIGHT,
                    PROCARRIER,
                    DHL_REFERENCE_API,
                    SEINO_API,
                    WSPEXPRESS,
                    KRONOS,
                    TOTAL_EXPRESS_API,
                    PARCLL,
                    XPEDIGO,
                    STAR_TRACK_WEBHOOK,
                    GPOST,
                    UCS,
                    DMFGROUP,
                    COORDINADORA_API,
                    MARKEN,
                    NTL,
                    REDJEPAKKETJE,
                    ALLIED_EXPRESS_FTP,
                    MONDIALRELAY_ES,
                    NAEKO_FTP,
                    MHI,
                    SHIPPIFY,
                    MALCA_AMIT_API,
                    JTEXPRESS_SG_API,
                    DACHSER_WEB,
                    FLIGHTLG,
                    CAGO,
                    COM1_EXPRESS,
                    TONAMI_FTP,
                    PACKFLEET,
                    PUROLATOR_INTERNATIONAL,
                    WINESHIPPING_WEBHOOK,
                    DHL_ES_SFTP,
                    PCHOME_API,
                    CESKAPOSTA_API,
                    GORUSH,
                    HOMERUNNER,
                    AMAZON_ORDER,
                    EFWNOW_API,
                    CBL_LOGISTICA_API,
                    NIMBUSPOST,
                    LOGWIN_LOGISTICS,
                    NOWLOG_API,
                    DPD_NL,
                    GODEPENDABLE,
                    ESDEX,
                    LOGISYSTEMS_SFTP,
                    EXPEDITORS,
                    SNTGLOBAL_API,
                    SHIPX,
                    QINTL_API,
                    PACKS,
                    POSTNL_INTERNATIONAL,
                    AMAZON_EMAIL_PUSH,
                    DHL_API,
                    SPX,
                    AXLEHIRE,
                    ICSCOURIER,
                    DIALOGO_LOGISTICA,
                    SHUNBANG_EXPRESS,
                    TCS_API,
                    SF_EXPRESS_CN,
                    PACKETA,
                    SIC_TELIWAY,
                    MONDIALRELAY_FR,
                    INTIME_FTP,
                    JD_EXPRESS,
                    FASTBOX,
                    PATHEON,
                    INDIA_POST,
                    TIPSA_REF,
                    ECOFREIGHT,
                    VOX,
                    DIRECTFREIGHT_AU_REF,
                    BESTTRANSPORT_SFTP,
                    AUSTRALIA_POST_API,
                    FRAGILEPAK_SFTP,
                    FLIPXP,
                    VALUE_WEBHOOK,
                    DAESHIN,
                    SHERPA,
                    MWD_API,
                    SMARTKARGO,
                    DNJ_EXPRESS,
                    GOPEOPLE,
                    MYSENDLE_API,
                    ARAMEX_API,
                    PIDGE,
                    THAIPARCELS,
                    PANTHER_REFERENCE_API,
                    POSTAPLUS,
                    BUFFALO,
                    U_ENVIOS,
                    ELITE_CO,
                    ROCHE_INTERNAL_SFTP,
                    DBSCHENKER_ICELAND,
                    TNT_FR_REFERENCE,
                    NEWGISTICSAPI,
                    GLOVO,
                    GWLOGIS_API,
                    SPREETAIL_API,
                    MOOVA,
                    PLYCONGROUP,
                    USPS_WEBHOOK,
                    REIMAGINEDELIVERY,
                    EDF_FTP,
                    DAO365,
                    BIOCAIR_FTP,
                    RANSA_WEBHOOK,
                    SHIPXPRES,
                    COURANT_PLUS_API,
                    SHIPA,
                    HOMELOGISTICS,
                    DX,
                    POSTE_ITALIANE_PACCOCELERE,
                    TOLL_WEBHOOK,
                    LCTBR_API,
                    DX_FREIGHT,
                    DHL_SFTP,
                    SHIPROCKET,
                    UBER_WEBHOOK,
                    STATOVERNIGHT,
                    BURD,
                    FASTSHIP,
                    IBVENTURE_WEBHOOK,
                    GATI_KWE_API,
                    CRYOPDP_FTP,
                    HUBBED,
                    TIPSA_API,
                    ARASKARGO,
                    THIJS_NL,
                    ATSHEALTHCARE_REFERENCE,
                    _99_MINUTOS,
                    HELLENIC_POST,
                    HSM_GLOBAL,
                    MNX,
                    NMTRANSFER,
                    LOGYSTO,
                    INDIA_POST_INT,
                    AMAZON_FBA_SWISHIP_IN,
                    SRT_TRANSPORT,
                    BOMI,
                    DELIVERR_SFTP,
                    HSDEXPRESS,
                    SIMPLETIRE_WEBHOOK,
                    HUNTER_EXPRESS_SFTP,
                    UPS_API,
                    WOOYOUNG_LOGISTICS_SFTP,
                    PHSE_API,
                    WISH_EMAIL_PUSH,
                    NORTHLINE,
                    MEDAFRICA,
                    DPD_AT_SFTP,
                    ANTERAJA,
                    DHL_GLOBAL_FORWARDING_API,
                    LBCEXPRESS_API,
                    SIMSGLOBAL,
                    CDLDELIVERS,
                    TYP,
                    TESTING_COURIER_WEBHOOK,
                    PANDAGO_API,
                    ROYAL_MAIL_FTP,
                    THUNDEREXPRESS,
                    SECRETLAB_WEBHOOK,
                    SETEL,
                    JD_WORLDWIDE,
                    DPD_RU_API,
                    ARGENTS_WEBHOOK,
                    POSTONE,
                    TUSKLOGISTICS,
                    RHENUS_UK_API,
                    TAQBIN_SG_API,
                    INNTRALOG_SFTP,
                    DAYROSS,
                    CORREOSEXPRESS_API,
                    INTERNATIONAL_SEUR_API,
                    YODEL_API,
                    HEROEXPRESS,
                    DHL_SUPPLYCHAIN_IN,
                    URGENT_CARGUS,
                    FRONTDOORCORP,
                    JTEXPRESS_PH,
                    PARCELSTARS_WEBHOOK,
                    DPD_SK_SFTP,
                    MOVIANTO,
                    OZEPARTS_SHIPPING,
                    KARGOMKOLAY,
                    TRUNKRS,
                    OMNIRPS_WEBHOOK,
                    CHILEXPRESS,
                    TESTING_COURIER,
                    JNE_API,
                    BJSHOMEDELIVERY_FTP,
                    DEXPRESS_WEBHOOK,
                    USPS_API,
                    TRANSVIRTUAL,
                    SOLISTICA_API,
                    CHIENVENTURE_WEBHOOK,
                    DPD_UK_SFTP,
                    INPOST_UK,
                    JAVIT,
                    ZTO_DOMESTIC,
                    DHL_GT_API,
                    CEVA_TRACKING,
                    KOMON_EXPRESS,
                    EASTWESTCOURIER_FTP,
                    DANNIAO,
                    SPECTRAN,
                    DELIVER_IT,
                    RELAISCOLIS,
                    GLS_SPAIN_API,
                    POSTPLUS,
                    AIRTERRA,
                    GIO_ECOURIER_API,
                    DPD_CH_SFTP,
                    FEDEX_API,
                    INTERSMARTTRANS,
                    HERMES_UK_SFTP,
                    EXELOT_FTP,
                    DHL_PA_API,
                    VIRTRANSPORT_SFTP,
                    WORLDNET,
                    INSTABOX_WEBHOOK,
                    KNG,
                    FLASHEXPRESS_WEBHOOK,
                    MAGYAR_POSTA_API,
                    WESHIP_API,
                    OHI_WEBHOOK,
                    MUDITA,
                    BLUEDART_API,
                    T_CAT_API,
                    ADS,
                    HERMES_IT,
                    FITZMARK_API,
                    POSTI_API,
                    SMSA_EXPRESS_WEBHOOK,
                    TAMERGROUP_WEBHOOK,
                    LIVRAPIDE,
                    NIPPON_EXPRESS,
                    BETTERTRUCKS,
                    FAN,
                    PB_USPSFLATS_FTP,
                    PARCELRIGHT,
                    ITHINKLOGISTICS,
                    KERRY_EXPRESS_TH_WEBHOOK,
                    ECOUTIER,
                    SHOWL,
                    BRT_IT_API,
                    RIXONHK_API,
                    DBSCHENKER_API,
                    ILYANGLOGIS,
                    MAIL_BOX_ETC,
                    WESHIP,
                    DHL_GLOBAL_MAIL_API,
                    ACTIVOS24_API,
                    ATSHEALTHCARE,
                    LUWJISTIK,
                    GW_WORLD,
                    FAIRSENDEN_API,
                    SERVIP_WEBHOOK,
                    SWISHIP,
                    TANET,
                    HOTSIN_CARGO,
                    DIREX,
                    HUANTONG,
                    IMILE_API,
                    AUEXPRESS,
                    NYTLOGISTICS,
                    DSV_REFERENCE,
                    NOVOFARMA_WEBHOOK,
                    AITWORLDWIDE_SFTP,
                    SHOPOLIVE,
                    FNF_ZA,
                    DHL_ECOMMERCE_GC,
                    FETCHR,
                    STARLINKS_API,
                    YYEXPRESS,
                    SERVIENTREGA,
                    HANJIN,
                    SPANISH_SEUR_FTP,
                    DX_B2_B_CONNUM,
                    HELTHJEM_API,
                    INEXPOST,
                    A2_B_BA,
                    RHENUS_GROUP,
                    SBERLOGISTICS_RU,
                    MALCA_AMIT,
                    PPL,
                    OSM_WORLDWIDE_SFTP,
                    ACILOGISTIX,
                    OPTIMACOURIER,
                    NOVA_POSHTA_API,
                    LOGGI,
                    YIFAN,
                    MYDYNALOGIC,
                    MORNINGLOBAL,
                    CONCISE_API,
                    FXTRAN,
                    DELIVERYOURPARCEL_ZA,
                    UPARCEL,
                    MOBI_BR,
                    LOGINEXT_WEBHOOK,
                    EMS,
                    SPEEDY,
                    ZOOM_RED,
                    NAVLUNGO,
                    CASTLEPARCELS,
                    WEEE,
                    PACKALY,
                    YUNHUIPOST,
                    YOUPARCEL,
                    LEMAN,
                    MOOVIN,
                    URB_IT,
                    MULTIENTREGAPANAMA,
                    JUSDASR,
                    DISCOUNTPOST,
                    RHENUS_UK,
                    SWISHIP_JP,
                    GLS_US,
                    SMTL,
                    EMEGA,
                    EXPRESSONE_SV,
                    HEPSIJET,
                    WELIVERY,
                    BRINGER,
                    EASYROUTES,
                    MRW,
                    RPM,
                    DPD_PRT,
                    GLS_ROMANIA,
                    LMPARCEL,
                    GTAGSM,
                    DOMINO,
                    ESHIPPER,
                    TRANSPAK,
                    XINDUS,
                    AOYUE,
                    EASYPARCEL,
                    EXPRESSONE,
                    SENDEO_KARGO,
                    SPEEDAF,
                    ETOWER,
                    GCX,
                    NINJAVAN_VN,
                    ALLEGRO,
                    JUMPPOINT,
                    SHIPGLOBAL_US,
                    KINISI,
                    OAKH,
                    AWEST,
                    BARSAN,
                    ENERGOLOGISTIC,
                    MADROOEX,
                    GOBOLT,
                    SWISS_UNIVERSAL_EXPRESS,
                    IORDIRECT,
                    XMSZM,
                    GLS_HUN,
                    SENDY,
                    BRAUNSEXPRESS,
                    GRANDSLAMEXPRESS,
                    XGS,
                    OTSCHILE,
                    PACK_UP,
                    PARCELSTARS,
                    TEAMEXPRESSLLC,
                    ASYADEXPRESS,
                    TDN,
                    EARLYBIRD,
                    CACESA,
                    PARCELJET,
                    MNG_KARGO,
                    SUPERPACKLINE,
                    SPEEDX,
                    VESYL,
                    SKYKING,
                    DIRMENSAJERIA,
                    NETLOGIXGROUP,
                    ZYOU,
                    JAWAR,
                    AGSYSTEMS,
                    GPS,
                    PTT_KARGO,
                    MAERGO,
                    ARIHANTCOURIER,
                    VTFE,
                    YUNANT,
                    URBIFY,
                    PACK_MAN,
                    LIEFERGRUN,
                    OBIBOX,
                    PAIKEDA,
                    SCOTTY,
                    INTELCOM_CA,
                    SWE,
                    ASENDIA,
                    DPD_AT,
                    RELAY,
                    ATA,
                    SKYEXPRESS_INTERNATIONAL,
                    SURAT_KARGO,
                    SGLINK,
                    FLEETOPTICSINC,
                    SHOPLINE,
                    PIGGYSHIP,
                    LOGOIX,
                    KOLAY_GELSIN,
                    ASSOCIATED_COURIERS,
                    UPS_CHECKER,
                    WINESHIPPING,
                    SPEDISCI,
                    FOURKITES,
                    ETONAS,
                    FINMILE,
                    UNIUNI,
                    RODONAVES,
                    INPOST_IT,
                    TFORCE_FREIGHT,
                    RICHMOM,
                    FRANCO,
                    ECPARCEL,
                    FEDEX_CHINA,
                    GOFO_EXPRESS,
                    SHIPBOB,
                    JERSEYPOST_ATLAS,
                    CORETRAILS,
                    RHENUS_ITALY,
                    JADLOG,
                    JITSU,
                    YANWEN_EXPRESS,
                    DASHLINK,
                    SEINO_SUPER_EXPRESS,
                    FLOSHIP,
                    METROSCG,
                    SENDPARCEL,
                    P2_P,
                    CN_EXPRESS,
                    CIRROTRACK,
                    LAND_LOGISTICS,
                    VEHO,
                    MEDLINE,
                    VDTRACK,
                    SINO_SCM,
                    _3_PE_EXPRESS,
                    SWIFTX,
                    SFYDEXPRESS,
                    TOPTRANS,
                )
                .associateByTo(LinkedHashMap()) { constant -> constant.value }

        /** The constants in spec order; never contains an unknown value. */
        @JvmStatic
        fun knownValues(): List<ShipmentCarrier> =
            Collections.unmodifiableList(ArrayList(KNOWN.values))

        /** The constant for an exact wire value, or empty. Never constructs. */
        @JvmStatic
        fun lookup(raw: String?): Optional<ShipmentCarrier> =
            Optional.ofNullable(raw?.let(KNOWN::get))
    }
}
