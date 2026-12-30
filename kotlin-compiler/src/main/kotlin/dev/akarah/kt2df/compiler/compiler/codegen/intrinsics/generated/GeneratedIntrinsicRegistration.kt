package dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.generated


        import dev.akarah.kt2df.compiler.compiler.codegen.intrinsics.IntrinsicRegistry
        import dev.akarah.kt2df.compiler.codetemplate.varitem.args.args
        import dev.akarah.kt2df.compiler.compiler.codegen.repeat
        fun IntrinsicRegistry.generatedIntrinsics() {

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsVehicle_") {
        ifEntity("IsVehicle", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsOxidized_t") {
        ifEntity("IsOxidized", args {
            singleton("0", blockTag("Oxidization State", "Unaffected", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsProj_") {
        ifEntity("IsProj", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_HasCustomTag_stsn") {
        ifEntity("HasCustomTag", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsSheared_") {
        ifEntity("IsSheared", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsNear_tp1sn") {
        ifEntity("IsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsNear_tp2p2sn") {
        ifEntity("IsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsNear_tp3p3p3sn") {
        ifEntity("IsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsNear_tplsn") {
        ifEntity("IsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__StandingOn__v0p1") {
        ifEntity(" StandingOn ", args {
            choice("0", 0, args {
            
            plural("0", listOf(params[0]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__StandingOn__v0p2p2") {
        ifEntity(" StandingOn ", args {
            choice("0", 0, args {
            
            plural("0", listOf(params[0], params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__StandingOn__v0p3p3p3") {
        ifEntity(" StandingOn ", args {
            choice("0", 0, args {
            
            plural("0", listOf(params[0], params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__StandingOn__v0pl") {
        ifEntity(" StandingOn ", args {
            choice("0", 0, args {
            
            pluralListRef("0", params[0])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__StandingOn__v1p1") {
        ifEntity(" StandingOn ", args {
            choice("0", 1, args {
            
            plural("0", listOf(params[0]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__StandingOn__v1p2p2") {
        ifEntity(" StandingOn ", args {
            choice("0", 1, args {
            
            plural("0", listOf(params[0], params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__StandingOn__v1p3p3p3") {
        ifEntity(" StandingOn ", args {
            choice("0", 1, args {
            
            plural("0", listOf(params[0], params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__StandingOn__v1pl") {
        ifEntity(" StandingOn ", args {
            choice("0", 1, args {
            
            pluralListRef("0", params[0])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsGrounded_") {
        ifEntity("IsGrounded", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsType_p1") {
        ifEntity("IsType", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsType_p2p2") {
        ifEntity("IsType", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsType_p3p3p3") {
        ifEntity("IsType", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsType_pl") {
        ifEntity("IsType", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsMob_") {
        ifEntity("IsMob", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsCritical_") {
        ifEntity("IsCritical", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsItem_") {
        ifEntity("IsItem", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__IsRiding__tv0p1") {
        ifEntity(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 0, args {
            
            plural("0", listOf(params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__IsRiding__tv0p2p2") {
        ifEntity(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 0, args {
            
            plural("0", listOf(params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__IsRiding__tv0p3p3p3") {
        ifEntity(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 0, args {
            
            plural("0", listOf(params[1], params[2], params[3]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__IsRiding__tv0pl") {
        ifEntity(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 0, args {
            
            pluralListRef("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__IsRiding__tv1p1") {
        ifEntity(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 1, args {
            
            plural("0", listOf(params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__IsRiding__tv1p2p2") {
        ifEntity(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 1, args {
            
            plural("0", listOf(params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__IsRiding__tv1p3p3p3") {
        ifEntity(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 1, args {
            
            plural("0", listOf(params[1], params[2], params[3]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY__IsRiding__tv1pl") {
        ifEntity(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 1, args {
            
            pluralListRef("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_Exists_") {
        ifEntity("Exists", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsHitboxNear_tp1sn") {
        ifEntity("IsHitboxNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsHitboxNear_tp2p2sn") {
        ifEntity("IsHitboxNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsHitboxNear_tp3p3p3sn") {
        ifEntity("IsHitboxNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsHitboxNear_tplsn") {
        ifEntity("IsHitboxNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_HasPotion_ttp1") {
        ifEntity("HasPotion", args {
            singleton("0", blockTag("Check Properties", "None", params[0], 25))
            singleton("1", blockTag("Check Mode", "Has any effect", params[1], 26))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_HasPotion_ttp2p2") {
        ifEntity("HasPotion", args {
            singleton("0", blockTag("Check Properties", "None", params[0], 25))
            singleton("1", blockTag("Check Mode", "Has any effect", params[1], 26))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_HasPotion_ttp3p3p3") {
        ifEntity("HasPotion", args {
            singleton("0", blockTag("Check Properties", "None", params[0], 25))
            singleton("1", blockTag("Check Mode", "Has any effect", params[1], 26))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_HasPotion_ttpl") {
        ifEntity("HasPotion", args {
            singleton("0", blockTag("Check Properties", "None", params[0], 25))
            singleton("1", blockTag("Check Mode", "Has any effect", params[1], 26))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_NameEquals_tp1") {
        ifEntity("NameEquals", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_NameEquals_tp2p2") {
        ifEntity("NameEquals", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_NameEquals_tp3p3p3") {
        ifEntity("NameEquals", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_NameEquals_tpl") {
        ifEntity("NameEquals", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_ENTITY_IsWaxed_") {
        ifEntity("IsWaxed", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_LoadedBuckets_svst") {
        setVar("LoadedBuckets", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_String_tsvp1") {
        setVar("String", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_String_tsvp2p2") {
        setVar("String", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_String_tsvp3p3p3") {
        setVar("String", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_String_tsvpl") {
        setVar("String", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AllRegexGroups_svstst") {
        setVar("AllRegexGroups", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleMat_svsp") {
        setVar("GetParticleMat", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleSprd_svspsnsn") {
        setVar("SetParticleSprd", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveItemAttrs_ttsvsi") {
        setVar("RemoveItemAttrs", args {
            singleton("0", blockTag("Slot", "All", params[0], 25))
            singleton("1", blockTag("Attribute", "All", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svp1") {
        setVar("AppendValue", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svp2p2") {
        setVar("AppendValue", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svp3p3p3") {
        setVar("AppendValue", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendValue_svpl") {
        setVar("AppendValue", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetUseCooldown_svsisn") {
        setVar("SetUseCooldown", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_mod_tsvsnsn") {
        setVar("%", args {
            singleton("0", blockTag("Remainder Mode", "Remainder", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemAttribute_ttsvsi") {
        setVar("GetItemAttribute", args {
            singleton("0", blockTag("Attribute", "Air drag modifier", params[0], 25))
            singleton("1", blockTag("Active Equipment Slot", "Any", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ClearDict_sv") {
        setVar("ClearDict", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_plus_svp2p2") {
        setVar("+", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_plus_svp3p3p3") {
        setVar("+", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_plus_svp4p4p4p4") {
        setVar("+", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_plus_svpl") {
        setVar("+", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_minus_svp2p2") {
        setVar("-", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_minus_svp3p3p3") {
        setVar("-", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_minus_svp4p4p4p4") {
        setVar("-", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_minus_svpl") {
        setVar("-", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetItemName__svsi") {
        setVar(" GetItemName ", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemRarity_svsi") {
        setVar("GetItemRarity", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_MultiplyVector_svsvsn") {
        setVar("MultiplyVector", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_slash_tsvp2p2") {
        setVar("/", args {
            singleton("0", blockTag("Division Mode", "Default", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_slash_tsvp3p3p3") {
        setVar("/", args {
            singleton("0", blockTag("Division Mode", "Default", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_slash_tsvp4p4p4p4") {
        setVar("/", args {
            singleton("0", blockTag("Division Mode", "Default", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_slash_tsvpl") {
        setVar("/", args {
            singleton("0", blockTag("Division Mode", "Default", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DestructureList_slp1") {
        setVar("DestructureList", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DestructureList_slp2p2") {
        setVar("DestructureList", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DestructureList_slp3p3p3") {
        setVar("DestructureList", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DestructureList_slpl") {
        setVar("DestructureList", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogColumns_svsn") {
        setVar("DialogColumns", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetLecternPage_svsl") {
        setVar("GetLecternPage", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ShiftOnAxis_tsvslsn") {
        setVar("ShiftOnAxis", args {
            singleton("0", blockTag("Coordinate", "X", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_VectorBetween_svslsl") {
        setVar("VectorBetween", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBreakSound_svsiss") {
        setVar("SetBreakSound", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetVectorComp_tsvsv") {
        setVar("GetVectorComp", args {
            singleton("0", blockTag("Component", "X", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_eq_svsa") {
        setVar("=", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Base64Decode_tsvp1") {
        setVar("Base64Decode", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Base64Decode_tsvp2p2") {
        setVar("Base64Decode", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Base64Decode_tsvp3p3p3") {
        setVar("Base64Decode", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Base64Decode_tsvpl") {
        setVar("Base64Decode", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AlignLoc_tttsvsl") {
        setVar("AlignLoc", args {
            singleton("0", blockTag("Alignment Mode", "Block center", params[0], 26))
            singleton("1", blockTag("Coordinates", "All coordinates", params[1], 25))
            singleton("2", blockTag("Rotation", "Keep rotation", params[2], 24))
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetParticleType__svstsp") {
        setVar(" SetParticleType ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCrossbowProj_svsi") {
        setVar("GetCrossbowProj", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetParticleType__svsp") {
        setVar(" GetParticleType ", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Raycast_ttsvslsn") {
        setVar("Raycast", args {
            singleton("0", blockTag("Entity Collision", "False", params[0], 25))
            singleton("1", blockTag("Block Collision", "All blocks", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RotateAroundVec_tsvsvsvsn") {
        setVar("RotateAroundVec", args {
            singleton("0", blockTag("Angle Units", "Degrees", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleMotion_svsp") {
        setVar("GetParticleMotion", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetTooltipStyle_svsist") {
        setVar("SetTooltipStyle", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleMotion_svspsvsn") {
        setVar("SetParticleMotion", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Average_svp1") {
        setVar("Average", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Average_svp2p2") {
        setVar("Average", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Average_svp3p3p3") {
        setVar("Average", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Average_svpl") {
        setVar("Average", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ClampLoc_tsvslslsl") {
        setVar("ClampLoc", args {
            singleton("0", blockTag("Coordinates", "All coordinates", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetMapTexture_svsist") {
        setVar("SetMapTexture", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SortDict_ttsvsd") {
        setVar("SortDict", args {
            singleton("0", blockTag("Sorting Type", "Sort by Key", params[0], 25))
            singleton("1", blockTag("Sorting Order", "Ascending", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetLecternBook_svsl") {
        setVar("GetLecternBook", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_x_svp2p2") {
        setVar("x", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_x_svp3p3p3") {
        setVar("x", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_x_svp4p4p4p4") {
        setVar("x", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_x_svpl") {
        setVar("x", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SaveBucket_svstst") {
        setVar("SaveBucket", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DotProduct_svsvsv") {
        setVar("DotProduct", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetArmorTrim_ttsvsi") {
        setVar("SetArmorTrim", args {
            singleton("0", blockTag("Trim Pattern", "None", params[0], 25))
            singleton("1", blockTag("Trim Material", "Amethyst", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_PopListValue_svslsn") {
        setVar("PopListValue", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleOpac_svspsn") {
        setVar("SetParticleOpac", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RepeatString_svstsn") {
        setVar("RepeatString", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_JoinString_svslstst") {
        setVar("JoinString", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ReverseList_svsl") {
        setVar("ReverseList", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_FaceLocation_tsvslsl") {
        setVar("FaceLocation", args {
            singleton("0", blockTag("Face Direction", "Toward location", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetSoundType__tsvss") {
        setVar(" GetSoundType ", args {
            singleton("0", blockTag("Return Type", "Sound key", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetSoundType__svssst") {
        setVar(" SetSoundType ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SplitString_tsvstst") {
        setVar("SplitString", args {
            singleton("0", blockTag("Strip Spaces", "Enable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_NormalRandom_tsvsnsn") {
        setVar("NormalRandom", args {
            singleton("0", blockTag("Distribution", "Normal", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemDialogInputID_svst") {
        setVar("RemDialogInputID", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AlignVector_svsv") {
        setVar("AlignVector", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetMaxAmount_svsisn") {
        setVar("SetMaxAmount", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SegmentList_svslsn") {
        setVar("SegmentList", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RGBColor_svv0sl") {
        setVar("RGBColor", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RGBColor_svv1snsnsn") {
        setVar("RGBColor", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            singleton("2", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_HSLColor_svv0sl") {
        setVar("HSLColor", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_HSLColor_svv1snsnsn") {
        setVar("HSLColor", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            singleton("2", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Logarithm_svsnsn") {
        setVar("Logarithm", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemAmount_svsi") {
        setVar("GetItemAmount", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemCdGroup_svsi") {
        setVar("GetItemCdGroup", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemDura_tsvsi") {
        setVar("GetItemDura", args {
            singleton("0", blockTag("Durability Type", "Get Damage", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ShiftInDirection_tsvslsn") {
        setVar("ShiftInDirection", args {
            singleton("0", blockTag("Direction", "Forward", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RotationVector_svsnsnsn") {
        setVar("RotationVector", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_JsonToValue_svst") {
        setVar("JsonToValue", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_WrapNum_svsnsnsn") {
        setVar("WrapNum", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ReplaceString_ttsvststst") {
        setVar("ReplaceString", args {
            singleton("0", blockTag("Regular Expressions", "Disable", params[0], 26))
            singleton("1", blockTag("Replacement Type", "All occurrences", params[1], 25))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemGlowing_tsvsi") {
        setVar("SetItemGlowing", args {
            singleton("0", blockTag("Glowing", "Enable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemName__svsip1") {
        setVar(" SetItemName ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemName__svsip2p2") {
        setVar(" SetItemName ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemName__svsip3p3p3") {
        setVar(" SetItemName ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemName__svsipl") {
        setVar(" SetItemName ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetLodestoneLoc_tsvsisl") {
        setVar("SetLodestoneLoc", args {
            singleton("0", blockTag("Require Lodestone at Location", "False", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_FlattenList_svsl") {
        setVar("FlattenList", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemRarity_tsvsi") {
        setVar("SetItemRarity", args {
            singleton("0", blockTag("Rarity", "Default for item type", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBucketVar_svsvststst") {
        setVar("GetBucketVar", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBookSigned_tsvsi") {
        setVar("SetBookSigned", args {
            singleton("0", blockTag("Sign", "Enable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBundleItems_svsi") {
        setVar("GetBundleItems", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleAmount_svsp") {
        setVar("GetParticleAmount", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RandomVector_svsn") {
        setVar("RandomVector", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetUseCooldown_svsi") {
        setVar("GetUseCooldown", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SubtractVectors_svp1") {
        setVar("SubtractVectors", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SubtractVectors_svp2p2") {
        setVar("SubtractVectors", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SubtractVectors_svp3p3p3") {
        setVar("SubtractVectors", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SubtractVectors_svpl") {
        setVar("SubtractVectors", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AllRegexMatches_tsvstst") {
        setVar("AllRegexMatches", args {
            singleton("0", blockTag("Return Type", "Full Match", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SwapVectorComp_tsvsv") {
        setVar("SwapVectorComp", args {
            singleton("0", blockTag("Components to Swap", "X ⇄ Y", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleColor_svspstsn") {
        setVar("SetParticleColor", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetBookText__svsisn") {
        setVar(" GetBookText ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Vector_svv0snsnsn") {
        setVar("Vector", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            singleton("2", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Vector_svv1st") {
        setVar("Vector", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Distance_tsvslsl") {
        setVar("Distance", args {
            singleton("0", blockTag("Distance Type", "Distance 3D (X/Y/Z)", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Root_svsnsn") {
        setVar("Root", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleAmount_svspsn") {
        setVar("SetParticleAmount", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputText_tsvstscstsnsnsnsn") {
        setVar("DialogInputText", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ArcTangent2_tsvsnsn") {
        setVar("ArcTangent2", args {
            singleton("0", blockTag("Output Type", "Degrees", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetAllBlockData_tsvsl") {
        setVar("GetAllBlockData", args {
            singleton("0", blockTag("Hide Default", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCrossbowProj_svsip1") {
        setVar("SetCrossbowProj", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCrossbowProj_svsip2p2") {
        setVar("SetCrossbowProj", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCrossbowProj_svsip3p3p3") {
        setVar("SetCrossbowProj", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCrossbowProj_svsipl") {
        setVar("SetCrossbowProj", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_MaxNumber_svp1") {
        setVar("MaxNumber", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_MaxNumber_svp2p2") {
        setVar("MaxNumber", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_MaxNumber_svp3p3p3") {
        setVar("MaxNumber", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_MaxNumber_svpl") {
        setVar("MaxNumber", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetDictKeys_svsd") {
        setVar("GetDictKeys", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_TrimStyledText_svscsnsn") {
        setVar("TrimStyledText", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleMat_svspsi") {
        setVar("SetParticleMat", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCoord_ttsvsl") {
        setVar("GetCoord", args {
            singleton("0", blockTag("Coordinate Type", "Plot coordinate", params[0], 25))
            singleton("1", blockTag("Coordinate", "X", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetModelDataStrs_svsi") {
        setVar("GetModelDataStrs", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RandomLoc_svslsl") {
        setVar("RandomLoc", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetLodestoneLoc_svsi") {
        setVar("GetLodestoneLoc", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetItemAttribute__ttsvsi") {
        setVar(" GetItemAttribute ", args {
            singleton("0", blockTag("Attribute", "Air drag modifier", params[0], 25))
            singleton("1", blockTag("Active Equipment Slot", "Any", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemLeftover_svsisi") {
        setVar("SetItemLeftover", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetHeadOwner_tsvsi") {
        setVar("GetHeadOwner", args {
            singleton("0", blockTag("Text Value", "Owner Name", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendDict_svsd") {
        setVar("AppendDict", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemModel_svsist") {
        setVar("SetItemModel", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetColorChannels_tsvst") {
        setVar("GetColorChannels", args {
            singleton("0", blockTag("Color Channels", "RGB", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetListValue_svsnsa") {
        setVar("SetListValue", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogBodyText_svscsn") {
        setVar("DialogBodyText", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ClampVector_svsvsvsv") {
        setVar("ClampVector", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ValueToJson_svsn") {
        setVar("ValueToJson", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_BounceNum_svsnsnsn") {
        setVar("BounceNum", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Tangent_ttsvsn") {
        setVar("Tangent", args {
            singleton("0", blockTag("Tangent Variant", "Tangent", params[0], 25))
            singleton("1", blockTag("Input", "Degrees", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_pluseq_svp1") {
        setVar("+=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_pluseq_svp2p2") {
        setVar("+=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_pluseq_svp3p3p3") {
        setVar("+=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_pluseq_svpl") {
        setVar("+=", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetPotionType__svsp") {
        setVar(" GetPotionType ", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemColor_svsi") {
        setVar("GetItemColor", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCoord_ttsvslsn") {
        setVar("SetCoord", args {
            singleton("0", blockTag("Coordinate Type", "Plot coordinate", params[0], 25))
            singleton("1", blockTag("Coordinate", "X", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemTool_svsisnsn") {
        setVar("SetItemTool", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetItemEnchants__svsi") {
        setVar(" GetItemEnchants ", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GzipCompress_svp1") {
        setVar("GzipCompress", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GzipCompress_svp2p2") {
        setVar("GzipCompress", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GzipCompress_svp3p3p3") {
        setVar("GzipCompress", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GzipCompress_svpl") {
        setVar("GzipCompress", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBookAuthor_svsist") {
        setVar("SetBookAuthor", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemColor_svsist") {
        setVar("SetItemColor", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__RoundNumber__tsvsnsn") {
        setVar(" RoundNumber ", args {
            singleton("0", blockTag("Round Mode", "Nearest", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SortList_tsvsl") {
        setVar("SortList", args {
            singleton("0", blockTag("Sort Order", "Ascending", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveDictEntry_svstsa") {
        setVar("RemoveDictEntry", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_FormatTime_tsvsnst") {
        setVar("FormatTime", args {
            singleton("0", blockTag("Format", "2020/08/17 17:20:54", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleDur_svspsn") {
        setVar("SetParticleDur", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemEffects_svsi") {
        setVar("GetItemEffects", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__RemoveItemAttrs__ttsvsi") {
        setVar(" RemoveItemAttrs ", args {
            singleton("0", blockTag("Slot", "All", params[0], 25))
            singleton("1", blockTag("Attribute", "All", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_minuseq_svp1") {
        setVar("-=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_minuseq_svp2p2") {
        setVar("-=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_minuseq_svp3p3p3") {
        setVar("-=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_minuseq_svpl") {
        setVar("-=", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemTag_svsist") {
        setVar("GetItemTag", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendList_svp1") {
        setVar("AppendList", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendList_svp2p2") {
        setVar("AppendList", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendList_svp3p3p3") {
        setVar("AppendList", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AppendList_svpl") {
        setVar("AppendList", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBookAuthor_svsi") {
        setVar("GetBookAuthor", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_TrimList_svslsnsn") {
        setVar("TrimList", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GradientNoise_tttsvslsnsnsnsnsnsnsnsnsnsnsn") {
        setVar("GradientNoise", args {
            singleton("0", blockTag("Dimensions", "3D", params[0], 24))
            singleton("1", blockTag("Domain Fractal", "Progressive", params[1], 25))
            singleton("2", blockTag("Return Type", "Simplex", params[2], 26))
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
            singleton("9", params[9])
            singleton("10", params[10])
            singleton("11", params[11])
            singleton("12", params[12])
            singleton("13", params[13])
            singleton("14", params[14])
            singleton("15", params[15])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBlockSound_tsvsb") {
        setVar("GetBlockSound", args {
            singleton("0", blockTag("Sound Type", "Break Sound", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_NamedRegexGrps_svstst") {
        setVar("NamedRegexGrps", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ClearEnchants_svsi") {
        setVar("ClearEnchants", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Cosine_ttsvsn") {
        setVar("Cosine", args {
            singleton("0", blockTag("Cosine Variant", "Cosine", params[0], 25))
            singleton("1", blockTag("Input", "Degrees", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBreakSound_svsi") {
        setVar("GetBreakSound", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemByMCTag_tsvst") {
        setVar("GetItemByMCTag", args {
            singleton("0", blockTag("Return Value Tyep", "Material ID (golden_apple)", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleFade_svspst") {
        setVar("SetParticleFade", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetVectorComp_tsvsvsn") {
        setVar("SetVectorComp", args {
            singleton("0", blockTag("Component", "X", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ParseNumber_svst") {
        setVar("ParseNumber", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemWeapon_svsisnsn") {
        setVar("SetItemWeapon", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemItemEnchant_svsist") {
        setVar("RemItemEnchant", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetConsumable_tsvsi") {
        setVar("GetConsumable", args {
            singleton("0", blockTag("Consumable Property", "Nutrition", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetSoundVariant_svssst") {
        setVar("SetSoundVariant", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RandomizeList_svsl") {
        setVar("RandomizeList", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_HiddenComponents_tsvsip1") {
        setVar("HiddenComponents", args {
            singleton("0", blockTag("Hiding Mode", "Hide all", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_HiddenComponents_tsvsip2p2") {
        setVar("HiddenComponents", args {
            singleton("0", blockTag("Hiding Mode", "Hide all", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_HiddenComponents_tsvsip3p3p3") {
        setVar("HiddenComponents", args {
            singleton("0", blockTag("Hiding Mode", "Hide all", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_HiddenComponents_tsvsipl") {
        setVar("HiddenComponents", args {
            singleton("0", blockTag("Hiding Mode", "Hide all", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemModel_svsi") {
        setVar("GetItemModel", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBlockGrowth_tsvsl") {
        setVar("GetBlockGrowth", args {
            singleton("0", blockTag("Growth Unit", "Growth stage number", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_BytesToString_ttsvp1") {
        setVar("BytesToString", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", blockTag("Charset", "UTF-8", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_BytesToString_ttsvp2p2") {
        setVar("BytesToString", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", blockTag("Charset", "UTF-8", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_BytesToString_ttsvp3p3p3") {
        setVar("BytesToString", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", blockTag("Charset", "UTF-8", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_BytesToString_ttsvpl") {
        setVar("BytesToString", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", blockTag("Charset", "UTF-8", params[1], 25))
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ShiftAllDirections_svslsnsnsn") {
        setVar("ShiftAllDirections", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogTitle_svsc") {
        setVar("DialogTitle", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetAllItemTags_svsisd") {
        setVar("SetAllItemTags", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ContainerLock_svsl") {
        setVar("ContainerLock", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemWeapon_tsvsi") {
        setVar("GetItemWeapon", args {
            singleton("0", blockTag("Weapon Property", "Durability reduction per attack", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBlockPower_svsl") {
        setVar("GetBlockPower", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleSize_svsp") {
        setVar("GetParticleSize", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticlePower_svspsn") {
        setVar("SetParticlePower", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBundleItems_svv0sisl") {
        setVar("SetBundleItems", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBundleItems_svv1p1") {
        setVar("SetBundleItems", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            plural("0", listOf(params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBundleItems_svv1p2p2") {
        setVar("SetBundleItems", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            plural("0", listOf(params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBundleItems_svv1p3p3p3") {
        setVar("SetBundleItems", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            plural("0", listOf(params[1], params[2], params[3]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBundleItems_svv1pl") {
        setVar("SetBundleItems", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            pluralListRef("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemCdGroup_svstsi") {
        setVar("SetItemCdGroup", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ClearItemTag_svsi") {
        setVar("ClearItemTag", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__AddItemAttribute__tttsvsisnst") {
        setVar(" AddItemAttribute ", args {
            singleton("0", blockTag("Attribute", "Air drag modifier", params[0], 24))
            singleton("1", blockTag("Operation", "Add number", params[1], 25))
            singleton("2", blockTag("Active Equipment Slot", "Main hand", params[2], 26))
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_PurgeVars_ttp1") {
        setVar("PurgeVars", args {
            singleton("0", blockTag("Match Requirement", "Full word(s) in name", params[0], 25))
            singleton("1", blockTag("Ignore Case", "False", params[1], 26))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_PurgeVars_ttp2p2") {
        setVar("PurgeVars", args {
            singleton("0", blockTag("Match Requirement", "Full word(s) in name", params[0], 25))
            singleton("1", blockTag("Ignore Case", "False", params[1], 26))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_PurgeVars_ttp3p3p3") {
        setVar("PurgeVars", args {
            singleton("0", blockTag("Match Requirement", "Full word(s) in name", params[0], 25))
            singleton("1", blockTag("Ignore Case", "False", params[1], 26))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_PurgeVars_ttpl") {
        setVar("PurgeVars", args {
            singleton("0", blockTag("Match Requirement", "Full word(s) in name", params[0], 25))
            singleton("1", blockTag("Ignore Case", "False", params[1], 26))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ShiftAllAxes_svv0slsnsnsn") {
        setVar("ShiftAllAxes", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            singleton("2", params[3])
            singleton("3", params[4])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ShiftAllAxes_svv1snsnsn") {
        setVar("ShiftAllAxes", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AbsoluteValue_svsn") {
        setVar("AbsoluteValue", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ShiftOnVector_tsvslsvsn") {
        setVar("ShiftOnVector", args {
            singleton("0", blockTag("Add Location Rotation", "False", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SegmentString_svstsn") {
        setVar("SegmentString", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ShiftRotation_tsvslsn") {
        setVar("ShiftRotation", args {
            singleton("0", blockTag("Rotation Axis", "Pitch", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Bitwise_ttsvsnsn") {
        setVar("Bitwise", args {
            singleton("0", blockTag("Operator", "|", params[0], 26))
            singleton("1", blockTag("Bit Precision", "Default", params[1], 25))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemAttribute_tttsvsnsi") {
        setVar("AddItemAttribute", args {
            singleton("0", blockTag("Attribute", "Air drag modifier", params[0], 24))
            singleton("1", blockTag("Operation", "Add number", params[1], 25))
            singleton("2", blockTag("Active Equipment Slot", "Main hand", params[2], 26))
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCenterLoc_svp1") {
        setVar("GetCenterLoc", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCenterLoc_svp2p2") {
        setVar("GetCenterLoc", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCenterLoc_svp3p3p3") {
        setVar("GetCenterLoc", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCenterLoc_svpl") {
        setVar("GetCenterLoc", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetPotionType__svspst") {
        setVar(" SetPotionType ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetSoundVolume_svss") {
        setVar("GetSoundVolume", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RandomNumber_tsvsnsn") {
        setVar("RandomNumber", args {
            singleton("0", blockTag("Rounding Mode", "Whole number", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GzipDecompress_tsvp1") {
        setVar("GzipDecompress", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GzipDecompress_tsvp2p2") {
        setVar("GzipDecompress", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GzipDecompress_tsvp3p3p3") {
        setVar("GzipDecompress", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GzipDecompress_tsvpl") {
        setVar("GzipDecompress", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ContainerName_svsl") {
        setVar("ContainerName", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetConsumable_tttsvsisssnsnsn") {
        setVar("SetConsumable", args {
            singleton("0", blockTag("Can Always Eat", "False", params[0], 26))
            singleton("1", blockTag("Show Particles", "True", params[1], 25))
            singleton("2", blockTag("Consuming Animation", "Eat", params[2], 24))
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_LoadBucket_svstst") {
        setVar("LoadBucket", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBlockData_svslst") {
        setVar("GetBlockData", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_CrossProduct_svsvsv") {
        setVar("CrossProduct", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleRoll_svsp") {
        setVar("GetParticleRoll", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Noise_ttsvslsnsnsnsnsn") {
        setVar("Noise", args {
            singleton("0", blockTag("Return Type", "Simplex", params[0], 26))
            singleton("1", blockTag("Dimensions", "3D", params[1], 25))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_MinNumber_svp1") {
        setVar("MinNumber", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_MinNumber_svp2p2") {
        setVar("MinNumber", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_MinNumber_svp3p3p3") {
        setVar("MinNumber", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_MinNumber_svpl") {
        setVar("MinNumber", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ListLength_svsl") {
        setVar("ListLength", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Sine_ttsvsn") {
        setVar("Sine", args {
            singleton("0", blockTag("Sine Variant", "Sine", params[0], 25))
            singleton("1", blockTag("Input", "Degrees", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DirectionName_svsv") {
        setVar("DirectionName", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DedupList_svsl") {
        setVar("DedupList", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateDict_svslsl") {
        setVar("CreateDict", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemLeftover_svsi") {
        setVar("GetItemLeftover", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBlockByMCTag_tsvst") {
        setVar("GetBlockByMCTag", args {
            singleton("0", blockTag("Return Value Type", "Material ID (golden_apple)", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetVectorLength_svsvsn") {
        setVar("SetVectorLength", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateDialog_tttsvstsc") {
        setVar("CreateDialog", args {
            singleton("0", blockTag("Can Close With Escape", "True", params[0], 24))
            singleton("1", blockTag("After Action", "Close", params[1], 25))
            singleton("2", blockTag("Type", "Multi Action", params[2], 26))
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetPotionDur_svspsn") {
        setVar("SetPotionDur", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_BlockResistance_svsi") {
        setVar("BlockResistance", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetRegexGroup_svststv0st") {
        setVar("GetRegexGroup", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            choice("3", 0, args {
            
            singleton("0", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetRegexGroup_svststv1sn") {
        setVar("GetRegexGroup", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            choice("3", 1, args {
            
            singleton("0", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticlePower_svsp") {
        setVar("GetParticlePower", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemDura_tsvsisn") {
        setVar("SetItemDura", args {
            singleton("0", blockTag("Durability Type", "Set Damage", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetHeadTexture__tsvsist") {
        setVar(" SetHeadTexture ", args {
            singleton("0", blockTag("Code Flow", "Synchronous", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBreakability_tsvsi") {
        setVar("SetBreakability", args {
            singleton("0", blockTag("Breakability", "Unbreakable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetSignText__ttsvsl") {
        setVar(" GetSignText ", args {
            singleton("0", blockTag("Sign Line", "1", params[0], 26))
            singleton("1", blockTag("Sign Side", "Front", params[1], 25))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetDictValue_svstsa") {
        setVar("SetDictValue", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetAllCoords_tsvv0slsnsnsnsnsn") {
        setVar("SetAllCoords", args {
            singleton("0", blockTag("Coordinate Type", "Plot coordinate", params[0], 26))
            singleton("1", params[1])
            choice("2", 0, args {
            
            singleton("0", params[2])
            singleton("1", params[3])
            singleton("2", params[4])
            singleton("3", params[5])
            singleton("4", params[6])
            singleton("5", params[7])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetAllCoords_tsvv1snsnsnsnsn") {
        setVar("SetAllCoords", args {
            singleton("0", blockTag("Coordinate Type", "Plot coordinate", params[0], 26))
            singleton("1", params[1])
            choice("2", 1, args {
            
            singleton("1", params[2])
            singleton("2", params[3])
            singleton("3", params[4])
            singleton("4", params[5])
            singleton("5", params[6])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SaveUnloadBucket_svstst") {
        setVar("SaveUnloadBucket", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetAllItems_ttsv") {
        setVar("GetAllItems", args {
            singleton("0", blockTag("Include Items", "True", params[0], 26))
            singleton("1", blockTag("Include Blocks", "True", params[1], 25))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCanDestroy_svsip1") {
        setVar("SetCanDestroy", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCanDestroy_svsip2p2") {
        setVar("SetCanDestroy", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCanDestroy_svsip3p3p3") {
        setVar("SetCanDestroy", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCanDestroy_svsipl") {
        setVar("SetCanDestroy", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__GetItemLore__svsi") {
        setVar(" GetItemLore ", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveListIndex_svp1") {
        setVar("RemoveListIndex", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveListIndex_svp2p2") {
        setVar("RemoveListIndex", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveListIndex_svp3p3p3") {
        setVar("RemoveListIndex", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveListIndex_svpl") {
        setVar("RemoveListIndex", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_CellularNoise_ttttsvslsnsnsnsnsnsnsnsnsnsnsn") {
        setVar("CellularNoise", args {
            singleton("0", blockTag("Return Type", "Voronoi", params[0], 26))
            singleton("1", blockTag("Distance Calculation", "Euclidean", params[1], 25))
            singleton("2", blockTag("Domain Fractal", "Progressive", params[2], 24))
            singleton("3", blockTag("Dimensions", "3D", params[3], 23))
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
            singleton("9", params[9])
            singleton("10", params[10])
            singleton("11", params[11])
            singleton("12", params[12])
            singleton("13", params[13])
            singleton("14", params[14])
            singleton("15", params[15])
            singleton("16", params[16])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Base64Encode_svp1") {
        setVar("Base64Encode", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Base64Encode_svp2p2") {
        setVar("Base64Encode", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Base64Encode_svp3p3p3") {
        setVar("Base64Encode", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Base64Encode_svpl") {
        setVar("Base64Encode", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemTag_svsistsn") {
        setVar("SetItemTag", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_TrimString_svstsnsn") {
        setVar("TrimString", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetPotionAmp_svspsn") {
        setVar("SetPotionAmp", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCanDestroy_svsi") {
        setVar("GetCanDestroy", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RotateAroundAxis_ttsvsvsn") {
        setVar("RotateAroundAxis", args {
            singleton("0", blockTag("Axis", "X", params[0], 25))
            singleton("1", blockTag("Angle Units", "Degrees", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetModelDataNums_tsvsip1") {
        setVar("SetModelDataNums", args {
            singleton("0", blockTag("Model Value Type", "Floats", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetModelDataNums_tsvsip2p2") {
        setVar("SetModelDataNums", args {
            singleton("0", blockTag("Model Value Type", "Floats", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetModelDataNums_tsvsip3p3p3") {
        setVar("SetModelDataNums", args {
            singleton("0", blockTag("Model Value Type", "Floats", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetModelDataNums_tsvsipl") {
        setVar("SetModelDataNums", args {
            singleton("0", blockTag("Model Value Type", "Floats", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBookGen_tsvsi") {
        setVar("SetBookGen", args {
            singleton("0", blockTag("Book Generation", "Original", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_BlockHardness_svsi") {
        setVar("BlockHardness", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetPotionAmp_svsp") {
        setVar("GetPotionAmp", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBlockShape_svsl") {
        setVar("GetBlockShape", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetDictSize_svsd") {
        setVar("GetDictSize", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemAmount_svsisn") {
        setVar("SetItemAmount", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBookTitle_svsi") {
        setVar("GetBookTitle", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCase_tsvst") {
        setVar("SetCase", args {
            singleton("0", blockTag("Capitalization Type", "UPPERCASE", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetLight_tsvsl") {
        setVar("GetLight", args {
            singleton("0", blockTag("Light Type", "Combined light", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetDictValues_svsd") {
        setVar("GetDictValues", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ParseMiniMessage_ttsvst") {
        setVar("ParseMiniMessage", args {
            singleton("0", blockTag("Allowed Tags", "Style Only", params[0], 26))
            singleton("1", blockTag("Parse Legacy Color Codes", "False", params[1], 25))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetModelDataStrs_svsip1") {
        setVar("SetModelDataStrs", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetModelDataStrs_svsip2p2") {
        setVar("SetModelDataStrs", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetModelDataStrs_svsip3p3p3") {
        setVar("SetModelDataStrs", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetModelDataStrs_svsipl") {
        setVar("SetModelDataStrs", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemEnchant_svsistsn") {
        setVar("AddItemEnchant", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemToolRule_tsvsisnv0p1") {
        setVar("AddItemToolRule", args {
            singleton("0", blockTag("Correct Tool for Loot", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            choice("4", 0, args {
            
            plural("0", listOf(params[4]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemToolRule_tsvsisnv0p2p2") {
        setVar("AddItemToolRule", args {
            singleton("0", blockTag("Correct Tool for Loot", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            choice("4", 0, args {
            
            plural("0", listOf(params[4], params[5]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemToolRule_tsvsisnv0p3p3p3") {
        setVar("AddItemToolRule", args {
            singleton("0", blockTag("Correct Tool for Loot", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            choice("4", 0, args {
            
            plural("0", listOf(params[4], params[5], params[6]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemToolRule_tsvsisnv0pl") {
        setVar("AddItemToolRule", args {
            singleton("0", blockTag("Correct Tool for Loot", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            choice("4", 0, args {
            
            pluralListRef("0", params[4])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemToolRule_tsvsisnv1st") {
        setVar("AddItemToolRule", args {
            singleton("0", blockTag("Correct Tool for Loot", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            choice("4", 1, args {
            
            singleton("0", params[4])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetItemType_tsvsi") {
        setVar("GetItemType", args {
            singleton("0", blockTag("Return Value Type", "Item ID (golden_apple)", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetDirection_svsl") {
        setVar("GetDirection", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetLoreLine_svsisn") {
        setVar("GetLoreLine", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemMaxDura_svsisn") {
        setVar("SetItemMaxDura", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveString_tsvstp1") {
        setVar("RemoveString", args {
            singleton("0", blockTag("Regular Expressions", "Disable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveString_tsvstp2p2") {
        setVar("RemoveString", args {
            singleton("0", blockTag("Regular Expressions", "Disable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveString_tsvstp3p3p3") {
        setVar("RemoveString", args {
            singleton("0", blockTag("Regular Expressions", "Disable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveString_tsvstpl") {
        setVar("RemoveString", args {
            singleton("0", blockTag("Regular Expressions", "Disable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveItemTag_svsist") {
        setVar("RemoveItemTag", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleSize_svspsnsn") {
        setVar("SetParticleSize", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetPotionDur_svsp") {
        setVar("GetPotionDur", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp1p1") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6]))
            plural("7", listOf(params[7]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp1p2p2") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6]))
            plural("7", listOf(params[7], params[8]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp1p3p3p3") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6]))
            plural("7", listOf(params[7], params[8], params[9]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp1pl") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6]))
            pluralListRef("7", params[7])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp2p2p1") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6], params[7]))
            plural("7", listOf(params[8]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp2p2p2p2") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6], params[7]))
            plural("7", listOf(params[8], params[9]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp2p2p3p3p3") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6], params[7]))
            plural("7", listOf(params[8], params[9], params[10]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp2p2pl") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6], params[7]))
            pluralListRef("7", params[8])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp3p3p3p1") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6], params[7], params[8]))
            plural("7", listOf(params[9]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp3p3p3p2p2") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6], params[7], params[8]))
            plural("7", listOf(params[9], params[10]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp3p3p3p3p3p3") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6], params[7], params[8]))
            plural("7", listOf(params[9], params[10], params[11]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstp3p3p3pl") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            plural("6", listOf(params[6], params[7], params[8]))
            pluralListRef("7", params[9])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstplp1") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            pluralListRef("6", params[6])
            plural("7", listOf(params[7]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstplp2p2") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            pluralListRef("6", params[6])
            plural("7", listOf(params[7], params[8]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstplp3p3p3") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            pluralListRef("6", params[6])
            plural("7", listOf(params[7], params[8], params[9]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputOption_tsvstscsnstplpl") {
        setVar("DialogInputOption", args {
            singleton("0", blockTag("Show Label", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            pluralListRef("6", params[6])
            pluralListRef("7", params[7])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_IndexOfSubstring_ttsvststsn") {
        setVar("IndexOfSubstring", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 25))
            singleton("1", blockTag("Search Type", "First occurrence", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleSprd_tsvsp") {
        setVar("GetParticleSprd", args {
            singleton("0", blockTag("Spread", "Horizontal", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ReflectVector_svsvsv") {
        setVar("ReflectVector", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBookTitle_svsist") {
        setVar("SetBookTitle", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DecimalRGB_svst") {
        setVar("DecimalRGB", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ClearItemAttrs_svsi") {
        setVar("ClearItemAttrs", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetDirection__svslsv") {
        setVar(" SetDirection ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemEnchants__svsisd") {
        setVar(" SetItemEnchants ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBookText_svsiv0scsn") {
        setVar("SetBookText", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 0, args {
            
            singleton("0", params[2])
            singleton("1", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBookText_svsiv1p1") {
        setVar("SetBookText", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 1, args {
            
            plural("0", listOf(params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBookText_svsiv1p2p2") {
        setVar("SetBookText", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 1, args {
            
            plural("0", listOf(params[2], params[3]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBookText_svsiv1p3p3p3") {
        setVar("SetBookText", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 1, args {
            
            plural("0", listOf(params[2], params[3], params[4]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetBookText_svsiv1pl") {
        setVar("SetBookText", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 1, args {
            
            pluralListRef("0", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RandomValue_svp1") {
        setVar("RandomValue", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RandomValue_svp2p2") {
        setVar("RandomValue", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RandomValue_svp3p3p3") {
        setVar("RandomValue", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RandomValue_svpl") {
        setVar("RandomValue", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemType_svv0sist") {
        setVar("SetItemType", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemType_svv1st") {
        setVar("SetItemType", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetListValue_svslsn") {
        setVar("GetListValue", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_HSBColor_svv0sl") {
        setVar("HSBColor", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_HSBColor_svv1snsnsn") {
        setVar("HSBColor", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            singleton("2", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Interpolate_ttsvsnsnsn") {
        setVar("Interpolate", args {
            singleton("0", blockTag("Easing", "Linear", params[0], 25))
            singleton("1", blockTag("Direction", "In", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetSoundVariant_svss") {
        setVar("GetSoundVariant", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ClearFormatting_svsc") {
        setVar("ClearFormatting", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_InsertListValue_svsnsa") {
        setVar("InsertListValue", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogBodyItem_tsvsisnsnscsn") {
        setVar("DialogBodyItem", args {
            singleton("0", blockTag("Show Tooltip", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddDialogButton_tsvscscstsn") {
        setVar("AddDialogButton", args {
            singleton("0", blockTag("Button Type", "ID", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_PurgeBucket_stst") {
        setVar("PurgeBucket", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleDur_svsp") {
        setVar("GetParticleDur", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetSoundVolume_svsssn") {
        setVar("SetSoundVolume", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBucketVars_svsvststp1") {
        setVar("GetBucketVars", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            plural("4", listOf(params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBucketVars_svsvststp2p2") {
        setVar("GetBucketVars", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            plural("4", listOf(params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBucketVars_svsvststp3p3p3") {
        setVar("GetBucketVars", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            plural("4", listOf(params[4], params[5], params[6]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBucketVars_svsvststpl") {
        setVar("GetBucketVars", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            pluralListRef("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddVectors_svp1") {
        setVar("AddVectors", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddVectors_svp2p2") {
        setVar("AddVectors", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddVectors_svp3p3p3") {
        setVar("AddVectors", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddVectors_svpl") {
        setVar("AddVectors", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SanitizeTags_svst") {
        setVar("SanitizeTags", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleFade_svsp") {
        setVar("GetParticleFade", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetTooltipStyle_svsi") {
        setVar("GetTooltipStyle", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleColor_svsp") {
        setVar("GetParticleColor", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetSoundPitch_svssv0sn") {
        setVar("SetSoundPitch", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 0, args {
            
            singleton("0", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetSoundPitch_svssv1st") {
        setVar("SetSoundPitch", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 1, args {
            
            singleton("0", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetCanPlaceOn_svsi") {
        setVar("GetCanPlaceOn", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetPotSherds_svsisisisisi") {
        setVar("SetPotSherds", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_StringLength_svst") {
        setVar("StringLength", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_StyledText_ttsvp1") {
        setVar("StyledText", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_StyledText_ttsvp2p2") {
        setVar("StyledText", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_StyledText_ttsvp3p3p3") {
        setVar("StyledText", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_StyledText_ttsvpl") {
        setVar("StyledText", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetMiniMessageExpr_svsc") {
        setVar("GetMiniMessageExpr", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemLore__svsiv0scsn") {
        setVar(" SetItemLore ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 0, args {
            
            singleton("0", params[2])
            singleton("1", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemLore__svsiv1") {
        setVar(" SetItemLore ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 1, args {
            
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemLore__svsiv1p1") {
        setVar(" SetItemLore ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 1, args {
            
            plural("0", listOf(params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemLore__svsiv1p2p2") {
        setVar(" SetItemLore ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 1, args {
            
            plural("0", listOf(params[2], params[3]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE__SetItemLore__svsiv1pl") {
        setVar(" SetItemLore ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            choice("2", 1, args {
            
            pluralListRef("0", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemEffects_svsip1") {
        setVar("SetItemEffects", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemEffects_svsip2p2") {
        setVar("SetItemEffects", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemEffects_svsip3p3p3") {
        setVar("SetItemEffects", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemEffects_svsipl") {
        setVar("SetItemEffects", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_sv") {
        setVar("CreateList", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_svp1") {
        setVar("CreateList", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_svp2p2") {
        setVar("CreateList", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_CreateList_svpl") {
        setVar("CreateList", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetContainerItems_tsvsl") {
        setVar("GetContainerItems", args {
            singleton("0", blockTag("Ignore Empty Slots", "False", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetModelDataNums_tsvsi") {
        setVar("GetModelDataNums", args {
            singleton("0", blockTag("Model Value Type", "Floats", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ShiftToward_svslslsn") {
        setVar("ShiftToward", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetItemHideTooltip_tsvsi") {
        setVar("SetItemHideTooltip", args {
            singleton("0", blockTag("Tooltip", "Enable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBlockDrops_svslsi") {
        setVar("GetBlockDrops", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetParticleOpac_svsp") {
        setVar("GetParticleOpac", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_Exponent_svsnsn") {
        setVar("Exponent", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetValueIndex_tsvslsa") {
        setVar("GetValueIndex", args {
            singleton("0", blockTag("Search Order", "Ascending (first index)", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemLore_svsip1") {
        setVar("AddItemLore", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemLore_svsip2p2") {
        setVar("AddItemLore", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemLore_svsip3p3p3") {
        setVar("AddItemLore", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_AddItemLore_svsipl") {
        setVar("AddItemLore", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputRange_svstscsnsnsnsnsnst") {
        setVar("DialogInputRange", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetParticleRoll_svspsn") {
        setVar("SetParticleRoll", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ClampNumber_svsnsnsn") {
        setVar("ClampNumber", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetSoundPitch_tsvss") {
        setVar("GetSoundPitch", args {
            singleton("0", blockTag("Return Value Type", "Pitch (number)", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_TranslateColors_tsvp1") {
        setVar("TranslateColors", args {
            singleton("0", blockTag("Translation Type", "From & to color", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_TranslateColors_tsvp2p2") {
        setVar("TranslateColors", args {
            singleton("0", blockTag("Translation Type", "From & to color", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_TranslateColors_tsvp3p3p3") {
        setVar("TranslateColors", args {
            singleton("0", blockTag("Translation Type", "From & to color", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_TranslateColors_tsvpl") {
        setVar("TranslateColors", args {
            singleton("0", blockTag("Translation Type", "From & to color", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetAllItemTags_svsi") {
        setVar("GetAllItemTags", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveListValue_tsvp1") {
        setVar("RemoveListValue", args {
            singleton("0", blockTag("Items to remove", "All Matches", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveListValue_tsvp2p2") {
        setVar("RemoveListValue", args {
            singleton("0", blockTag("Items to remove", "All Matches", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveListValue_tsvp3p3p3") {
        setVar("RemoveListValue", args {
            singleton("0", blockTag("Items to remove", "All Matches", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_RemoveListValue_tsvpl") {
        setVar("RemoveListValue", args {
            singleton("0", blockTag("Items to remove", "All Matches", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ValueNoise_tttsvslsnsnsnsnsnsnsnsnsnsnsn") {
        setVar("ValueNoise", args {
            singleton("0", blockTag("Dimensions", "3D", params[0], 24))
            singleton("1", blockTag("Domain Fractal", "Progressive", params[1], 25))
            singleton("2", blockTag("Return Type", "Value", params[2], 26))
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
            singleton("9", params[9])
            singleton("10", params[10])
            singleton("11", params[11])
            singleton("12", params[12])
            singleton("13", params[13])
            singleton("14", params[14])
            singleton("15", params[15])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_WebResponse_tttsvstst") {
        setVar("WebResponse", args {
            singleton("0", blockTag("Request Method", "Post", params[0], 25))
            singleton("1", blockTag("Content Type", "text/plain", params[1], 26))
            singleton("2", blockTag("Code Flow", "Synchronous", params[2], 24))
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCanPlaceOn_svsip1") {
        setVar("SetCanPlaceOn", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCanPlaceOn_svsip2p2") {
        setVar("SetCanPlaceOn", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCanPlaceOn_svsip3p3p3") {
        setVar("SetCanPlaceOn", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetCanPlaceOn_svsipl") {
        setVar("SetCanPlaceOn", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBookGen_svsi") {
        setVar("GetBookGen", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetBlockType_tsvsl") {
        setVar("GetBlockType", args {
            singleton("0", blockTag("Return Value Type", "Block ID (oak_log)", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetDictValue_svsdst") {
        setVar("GetDictValue", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_SetDialogType_tsv") {
        setVar("SetDialogType", args {
            singleton("0", blockTag("Type", "Multi Action", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetVectorLength_tsvsv") {
        setVar("GetVectorLength", args {
            singleton("0", blockTag("Length Type", "Length", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_DialogInputBool_tsvstsc") {
        setVar("DialogInputBool", args {
            singleton("0", blockTag("Initial Value", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_JoinStyledText_svslscsc") {
        setVar("JoinStyledText", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_ContentLength_svsc") {
        setVar("ContentLength", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_StringToBytes_ttsvst") {
        setVar("StringToBytes", args {
            singleton("0", blockTag("Signed", "True", params[0], 26))
            singleton("1", blockTag("Charset", "UTF-8", params[1], 25))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SET_VARIABLE_GetMaxAmount_svsi") {
        setVar("GetMaxAmount", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_StopRepeat_") {
        control("StopRepeat", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_Return_") {
        control("Return", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_PrintDebug_ttttt") {
        control("PrintDebug", args {
            singleton("0", blockTag("Permission", "Developer", params[0], 22))
            singleton("1", blockTag("Text Value Merging", "Add Spaces", params[1], 23))
            singleton("2", blockTag("Highlighting", "None", params[2], 24))
            singleton("3", blockTag("Sound", "Default", params[3], 25))
            singleton("4", blockTag("Message Style", "Debug", params[4], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_PrintDebug_tttttp1") {
        control("PrintDebug", args {
            singleton("0", blockTag("Permission", "Developer", params[0], 22))
            singleton("1", blockTag("Text Value Merging", "Add Spaces", params[1], 23))
            singleton("2", blockTag("Highlighting", "None", params[2], 24))
            singleton("3", blockTag("Sound", "Default", params[3], 25))
            singleton("4", blockTag("Message Style", "Debug", params[4], 26))
            plural("5", listOf(params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_PrintDebug_tttttp2p2") {
        control("PrintDebug", args {
            singleton("0", blockTag("Permission", "Developer", params[0], 22))
            singleton("1", blockTag("Text Value Merging", "Add Spaces", params[1], 23))
            singleton("2", blockTag("Highlighting", "None", params[2], 24))
            singleton("3", blockTag("Sound", "Default", params[3], 25))
            singleton("4", blockTag("Message Style", "Debug", params[4], 26))
            plural("5", listOf(params[5], params[6]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_PrintDebug_tttttpl") {
        control("PrintDebug", args {
            singleton("0", blockTag("Permission", "Developer", params[0], 22))
            singleton("1", blockTag("Text Value Merging", "Add Spaces", params[1], 23))
            singleton("2", blockTag("Highlighting", "None", params[2], 24))
            singleton("3", blockTag("Sound", "Default", params[3], 25))
            singleton("4", blockTag("Message Style", "Debug", params[4], 26))
            pluralListRef("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_ReturnNTimes_") {
        control("ReturnNTimes", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_Skip_") {
        control("Skip", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_End_") {
        control("End", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_EndAllThreads_t") {
        control("EndAllThreads", args {
            singleton("0", blockTag("End Current Thread", "True", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.CONTROL_Wait_tsn") {
        control("Wait", args {
            singleton("0", blockTag("Time Unit", "Ticks", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetHotbar_p1") {
        playerAction("SetHotbar", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetHotbar_p2p2") {
        playerAction("SetHotbar", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetHotbar_p3p3p3") {
        playerAction("SetHotbar", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetHotbar_pl") {
        playerAction("SetHotbar", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetReducedDebug_t") {
        playerAction("SetReducedDebug", args {
            singleton("0", blockTag("Reduced Debug Info Enabled", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_CloseInv_t") {
        playerAction("CloseInv", args {
            singleton("0", blockTag("Close Player Inventory", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveItems_p1sn") {
        playerAction("GiveItems", args {
            plural("0", listOf(params[0]))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveItems_p2p2sn") {
        playerAction("GiveItems", args {
            plural("0", listOf(params[0], params[1]))
            singleton("1", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveItems_p3p3p3sn") {
        playerAction("GiveItems", args {
            plural("0", listOf(params[0], params[1], params[2]))
            singleton("1", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveItems_plsn") {
        playerAction("GiveItems", args {
            pluralListRef("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetHandCrafting_t") {
        playerAction("SetHandCrafting", args {
            singleton("0", blockTag("Allow Hand Crafting", "Disable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleSphere_spslsn") {
        playerAction("ParticleSphere", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetVelocity_tsv") {
        playerAction("SetVelocity", args {
            singleton("0", blockTag("Add to Current Velocity", "False", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Particle_p1sl") {
        playerAction("Particle", args {
            plural("0", listOf(params[0]))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Particle_p2p2sl") {
        playerAction("Particle", args {
            plural("0", listOf(params[0], params[1]))
            singleton("1", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Particle_p3p3p3sl") {
        playerAction("Particle", args {
            plural("0", listOf(params[0], params[1], params[2]))
            singleton("1", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Particle_plsl") {
        playerAction("Particle", args {
            pluralListRef("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_AddInvRow_tp1") {
        playerAction("AddInvRow", args {
            singleton("0", blockTag("New Row Position", "Bottom row", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_AddInvRow_tp2p2") {
        playerAction("AddInvRow", args {
            singleton("0", blockTag("New Row Position", "Bottom row", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_AddInvRow_tp3p3p3") {
        playerAction("AddInvRow", args {
            singleton("0", blockTag("New Row Position", "Bottom row", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_AddInvRow_tpl") {
        playerAction("AddInvRow", args {
            singleton("0", blockTag("New Row Position", "Bottom row", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayLightning_sl") {
        playerAction("DisplayLightning", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Damage_tsnst") {
        playerAction("Damage", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetInventory_p1") {
        playerAction("SetInventory", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetInventory_p2p2") {
        playerAction("SetInventory", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetInventory_p3p3p3") {
        playerAction("SetInventory", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetInventory_pl") {
        playerAction("SetInventory", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Heal_sn") {
        playerAction("Heal", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetSpawnPoint_sl") {
        playerAction("SetSpawnPoint", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetInventoryKept_t") {
        playerAction("SetInventoryKept", args {
            singleton("0", blockTag("Inventory Kept", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_LaunchUp_tsn") {
        playerAction("LaunchUp", args {
            singleton("0", blockTag("Add to Current Velocity", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GetTargetEntity_t") {
        playerAction("GetTargetEntity", args {
            singleton("0", blockTag("Ignore Blocks", "False", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_LoadInv_t") {
        playerAction("LoadInv", args {
            singleton("0", blockTag("Code Flow", "Synchronous", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ChatStyle_sc") {
        playerAction("ChatStyle", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Kick_") {
        playerAction("Kick", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetViewDistance_sn") {
        playerAction("SetViewDistance", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_MiscAttribute_ttsn") {
        playerAction("MiscAttribute", args {
            singleton("0", blockTag("Attribute", "Scale", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SpectateTarget_tst") {
        playerAction("SpectateTarget", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_HurtAnimation_sl") {
        playerAction("HurtAnimation", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SurvivalMode_") {
        playerAction("SurvivalMode", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayBellRing_tsl") {
        playerAction("DisplayBellRing", args {
            singleton("0", blockTag("Ring Direction", "North", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetStatus_sc") {
        playerAction("SetStatus", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetCursorItem_si") {
        playerAction("SetCursorItem", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetFireTicks_sn") {
        playerAction("SetFireTicks", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_CombatAttribute_ttsn") {
        playerAction("CombatAttribute", args {
            singleton("0", blockTag("Attribute", "Attack damage", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemoveInvRow_tsn") {
        playerAction("RemoveInvRow", args {
            singleton("0", blockTag("Row to Remove", "Bottom row", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_WakeUpAnimation_") {
        playerAction("WakeUpAnimation", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisableBlocks_p1") {
        playerAction("DisableBlocks", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisableBlocks_p2p2") {
        playerAction("DisableBlocks", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisableBlocks_p3p3p3") {
        playerAction("DisableBlocks", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisableBlocks_pl") {
        playerAction("DisableBlocks", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetScoreObj_sc") {
        playerAction("SetScoreObj", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ClearInv_tt") {
        playerAction("ClearInv", args {
            singleton("0", blockTag("Clear Mode", "Entire inventory", params[0], 26))
            singleton("1", blockTag("Clear Crafting and Cursor", "True", params[1], 25))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetFreezeTicks_tsn") {
        playerAction("SetFreezeTicks", args {
            singleton("0", blockTag("Ticking Locked", "Disable", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetGliding_t") {
        playerAction("SetGliding", args {
            singleton("0", blockTag("Gliding", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetRotation_snsn") {
        playerAction("SetRotation", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ClearItems_p1") {
        playerAction("ClearItems", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ClearItems_p2p2") {
        playerAction("ClearItems", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ClearItems_p3p3p3") {
        playerAction("ClearItems", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ClearItems_pl") {
        playerAction("ClearItems", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_OpenSign_tsl") {
        playerAction("OpenSign", args {
            singleton("0", blockTag("Sign Side", "Front", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetFlying_t") {
        playerAction("SetFlying", args {
            singleton("0", blockTag("Flying", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayBlockOpen_tsl") {
        playerAction("DisplayBlockOpen", args {
            singleton("0", blockTag("Container State", "Open", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendAdvancement_tscsi") {
        playerAction("SendAdvancement", args {
            singleton("0", blockTag("Toast Type", "Advancement", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetMenuItem_snsi") {
        playerAction("SetMenuItem", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_LaunchToward_ttslsn") {
        playerAction("LaunchToward", args {
            singleton("0", blockTag("Add to Current Velocity", "True", params[0], 25))
            singleton("1", blockTag("Ignore Distance", "False", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetArmor_v0sl") {
        playerAction("SetArmor", args {
            choice("0", 0, args {
            
            singleton("0", params[0])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetArmor_v1sisisisi") {
        playerAction("SetArmor", args {
            choice("0", 1, args {
            
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayGateway_tsl") {
        playerAction("DisplayGateway", args {
            singleton("0", blockTag("Animation Type", "Initial beam", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveSaturation_sn") {
        playerAction("GiveSaturation", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_NumEnvOption_tsn") {
        playerAction("NumEnvOption", args {
            singleton("0", blockTag("Environment Option", "Cloud fog end distance", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ColorEnvOption_tstsn") {
        playerAction("ColorEnvOption", args {
            singleton("0", blockTag("Environment Option", "Ambient light color", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayEquipment_stv0sl") {
        playerAction("DisplayEquipment", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayEquipment_stv1sisisisisisi") {
        playerAction("DisplayEquipment", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            singleton("2", params[3])
            singleton("3", params[4])
            singleton("4", params[5])
            singleton("5", params[6])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveExp_tsn") {
        playerAction("GiveExp", args {
            singleton("0", blockTag("Give Experience", "Points", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_FaceLocation_sl") {
        playerAction("FaceLocation", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ClearScoreboard_") {
        playerAction("ClearScoreboard", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ActionBar_ttp1") {
        playerAction("ActionBar", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ActionBar_ttp2p2") {
        playerAction("ActionBar", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ActionBar_ttp3p3p3") {
        playerAction("ActionBar", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ActionBar_ttpl") {
        playerAction("ActionBar", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetChatTag_p1") {
        playerAction("SetChatTag", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetChatTag_p2p2") {
        playerAction("SetChatTag", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetChatTag_p3p3p3") {
        playerAction("SetChatTag", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetChatTag_pl") {
        playerAction("SetChatTag", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ShiftWorldBorder_snsn") {
        playerAction("ShiftWorldBorder", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplaySignText_tttslp1") {
        playerAction("DisplaySignText", args {
            singleton("0", blockTag("Sign Side", "Front", params[0], 24))
            singleton("1", blockTag("Text Color", "Black", params[1], 25))
            singleton("2", blockTag("Glowing", "Disable", params[2], 26))
            singleton("3", params[3])
            plural("4", listOf(params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplaySignText_tttslp2p2") {
        playerAction("DisplaySignText", args {
            singleton("0", blockTag("Sign Side", "Front", params[0], 24))
            singleton("1", blockTag("Text Color", "Black", params[1], 25))
            singleton("2", blockTag("Glowing", "Disable", params[2], 26))
            singleton("3", params[3])
            plural("4", listOf(params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplaySignText_tttslp3p3p3") {
        playerAction("DisplaySignText", args {
            singleton("0", blockTag("Sign Side", "Front", params[0], 24))
            singleton("1", blockTag("Text Color", "Black", params[1], 25))
            singleton("2", blockTag("Glowing", "Disable", params[2], 26))
            singleton("3", params[3])
            plural("4", listOf(params[4], params[5], params[6]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplaySignText_tttslpl") {
        playerAction("DisplaySignText", args {
            singleton("0", blockTag("Sign Side", "Front", params[0], 24))
            singleton("1", blockTag("Text Color", "Black", params[1], 25))
            singleton("2", blockTag("Glowing", "Disable", params[2], 26))
            singleton("3", params[3])
            pluralListRef("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ExpandInv_p1") {
        playerAction("ExpandInv", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ExpandInv_p2p2") {
        playerAction("ExpandInv", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ExpandInv_p3p3p3") {
        playerAction("ExpandInv", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ExpandInv_pl") {
        playerAction("ExpandInv", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_LaunchProj_spslscsnsn") {
        playerAction("LaunchProj", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleCuboidA_tspslslsnsn") {
        playerAction("ParticleCuboidA", args {
            singleton("0", blockTag("Fill Type", "Wireframe", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlaySound_tp1sl") {
        playerAction("PlaySound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlaySound_tp2p2sl") {
        playerAction("PlaySound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlaySound_tp3p3p3sl") {
        playerAction("PlaySound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlaySound_tplsl") {
        playerAction("PlaySound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetCompass_sl") {
        playerAction("SetCompass", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_MobDisguise_sssc") {
        playerAction("MobDisguise", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_EnableBlocks_p1") {
        playerAction("EnableBlocks", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_EnableBlocks_p2p2") {
        playerAction("EnableBlocks", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_EnableBlocks_p3p3p3") {
        playerAction("EnableBlocks", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_EnableBlocks_pl") {
        playerAction("EnableBlocks", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_OpenBlockInv_sl") {
        playerAction("OpenBlockInv", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_LockDisgRotation_ttsnsn") {
        playerAction("LockDisgRotation", args {
            singleton("0", blockTag("Pitch", "No Change", params[0], 25))
            singleton("1", blockTag("Yaw", "No Change", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleCircleA_spslsnsn") {
        playerAction("ParticleCircleA", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetEquipment_tsi") {
        playerAction("SetEquipment", args {
            singleton("0", blockTag("Equipment Slot", "Main hand", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetDropsEnabled_t") {
        playerAction("SetDropsEnabled", args {
            singleton("0", blockTag("Spawn Death Drops", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendToPlot_st") {
        playerAction("SendToPlot", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemovePotion_p1") {
        playerAction("RemovePotion", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemovePotion_p2p2") {
        playerAction("RemovePotion", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemovePotion_p3p3p3") {
        playerAction("RemovePotion", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemovePotion_pl") {
        playerAction("RemovePotion", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayFracture_tp1sn") {
        playerAction("DisplayFracture", args {
            singleton("0", blockTag("Overwrite Previous Fracture", "True", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayFracture_tp2p2sn") {
        playerAction("DisplayFracture", args {
            singleton("0", blockTag("Overwrite Previous Fracture", "True", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayFracture_tp3p3p3sn") {
        playerAction("DisplayFracture", args {
            singleton("0", blockTag("Overwrite Previous Fracture", "True", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayFracture_tplsn") {
        playerAction("DisplayFracture", args {
            singleton("0", blockTag("Overwrite Previous Fracture", "True", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetEntityHidden_ttp1") {
        playerAction("SetEntityHidden", args {
            singleton("0", blockTag("Hidden", "Enable", params[0], 26))
            singleton("1", blockTag("Ignore Formatting", "True", params[1], 25))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetEntityHidden_ttp2p2") {
        playerAction("SetEntityHidden", args {
            singleton("0", blockTag("Hidden", "Enable", params[0], 26))
            singleton("1", blockTag("Ignore Formatting", "True", params[1], 25))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetEntityHidden_ttp3p3p3") {
        playerAction("SetEntityHidden", args {
            singleton("0", blockTag("Hidden", "Enable", params[0], 26))
            singleton("1", blockTag("Ignore Formatting", "True", params[1], 25))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetEntityHidden_ttpl") {
        playerAction("SetEntityHidden", args {
            singleton("0", blockTag("Hidden", "Enable", params[0], 26))
            singleton("1", blockTag("Ignore Formatting", "True", params[1], 25))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetSidebar_t") {
        playerAction("SetSidebar", args {
            singleton("0", blockTag("Sidebar", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetSlot_sn") {
        playerAction("SetSlot", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleRay_spslsvsn") {
        playerAction("ParticleRay", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleCuboid_tspslslsn") {
        playerAction("ParticleCuboid", args {
            singleton("0", blockTag("Fill Type", "Wireframe", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessageSeq_tp1sn") {
        playerAction("SendMessageSeq", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessageSeq_tp2p2sn") {
        playerAction("SendMessageSeq", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessageSeq_tp3p3p3sn") {
        playerAction("SendMessageSeq", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessageSeq_tplsn") {
        playerAction("SendMessageSeq", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetNamePrefix_tp1") {
        playerAction("SetNamePrefix", args {
            singleton("0", blockTag("Text Type", "Prefix", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetNamePrefix_tp2p2") {
        playerAction("SetNamePrefix", args {
            singleton("0", blockTag("Text Type", "Prefix", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetNamePrefix_tp3p3p3") {
        playerAction("SetNamePrefix", args {
            singleton("0", blockTag("Text Type", "Prefix", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetNamePrefix_tpl") {
        playerAction("SetNamePrefix", args {
            singleton("0", blockTag("Text Type", "Prefix", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ClearDispBlock_slsl") {
        playerAction("ClearDispBlock", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetRainLevel_snsn") {
        playerAction("SetRainLevel", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Undisguise_") {
        playerAction("Undisguise", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleSpiralA_spslsnsnsnsnsn") {
        playerAction("ParticleSpiralA", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_InstantRespawn_t") {
        playerAction("InstantRespawn", args {
            singleton("0", blockTag("Instant Respawn", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetScore_scsn") {
        playerAction("SetScore", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetNameColor_t") {
        playerAction("SetNameColor", args {
            singleton("0", blockTag("Name Color", "Black", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ReachAttribute_ttsn") {
        playerAction("ReachAttribute", args {
            singleton("0", blockTag("Attribute", "Block interaction range", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_OpenDialog_sd") {
        playerAction("OpenDialog", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetTickRate_sn") {
        playerAction("SetTickRate", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlayEntitySound_ttp1st") {
        playerAction("PlayEntitySound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            singleton("1", blockTag("Ignore Formatting", "True", params[1], 25))
            plural("2", listOf(params[2]))
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlayEntitySound_ttp2p2st") {
        playerAction("PlayEntitySound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            singleton("1", blockTag("Ignore Formatting", "True", params[1], 25))
            plural("2", listOf(params[2], params[3]))
            singleton("3", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlayEntitySound_ttp3p3p3st") {
        playerAction("PlayEntitySound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            singleton("1", blockTag("Ignore Formatting", "True", params[1], 25))
            plural("2", listOf(params[2], params[3], params[4]))
            singleton("3", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlayEntitySound_ttplst") {
        playerAction("PlayEntitySound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            singleton("1", blockTag("Ignore Formatting", "True", params[1], 25))
            pluralListRef("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetExp_tsn") {
        playerAction("SetExp", args {
            singleton("0", blockTag("Set Experience", "Level", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_MiningAttribute_ttsn") {
        playerAction("MiningAttribute", args {
            singleton("0", blockTag("Attribute", "Block break speed", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_KBAttribute_ttsn") {
        playerAction("KBAttribute", args {
            singleton("0", blockTag("Attribute", "Knockback resistance", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_MovementAttribute_ttsn") {
        playerAction("MovementAttribute", args {
            singleton("0", blockTag("Attribute", "Walking speed", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleSpiral_spslsnsnsnsn") {
        playerAction("ParticleSpiral", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_FallingAttribute_ttsn") {
        playerAction("FallingAttribute", args {
            singleton("0", blockTag("Attribute", "Gravity", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetAllowFlight_t") {
        playerAction("SetAllowFlight", args {
            singleton("0", blockTag("Allow Flight", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetMaxHealth_tsn") {
        playerAction("SetMaxHealth", args {
            singleton("0", blockTag("Heal Player to Max Health", "False", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION__RemoveBossBar__sn") {
        playerAction(" RemoveBossBar ", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_AdventureMode_") {
        playerAction("AdventureMode", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SpectatorMode_") {
        playerAction("SpectatorMode", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DispHeadTexture_slv0si") {
        playerAction("DispHeadTexture", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DispHeadTexture_slv1st") {
        playerAction("DispHeadTexture", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ClearPotions_") {
        playerAction("ClearPotions", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetTabListInfo_tttp1") {
        playerAction("SetTabListInfo", args {
            singleton("0", blockTag("Player List Field", "Header", params[0], 26))
            singleton("1", blockTag("Text Value Merging", "No spaces", params[1], 25))
            singleton("2", blockTag("Inherit Styles", "True", params[2], 24))
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetTabListInfo_tttp2p2") {
        playerAction("SetTabListInfo", args {
            singleton("0", blockTag("Player List Field", "Header", params[0], 26))
            singleton("1", blockTag("Text Value Merging", "No spaces", params[1], 25))
            singleton("2", blockTag("Inherit Styles", "True", params[2], 24))
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetTabListInfo_tttp3p3p3") {
        playerAction("SetTabListInfo", args {
            singleton("0", blockTag("Player List Field", "Header", params[0], 26))
            singleton("1", blockTag("Text Value Merging", "No spaces", params[1], 25))
            singleton("2", blockTag("Inherit Styles", "True", params[2], 24))
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetTabListInfo_tttpl") {
        playerAction("SetTabListInfo", args {
            singleton("0", blockTag("Player List Field", "Header", params[0], 26))
            singleton("1", blockTag("Text Value Merging", "No spaces", params[1], 25))
            singleton("2", blockTag("Inherit Styles", "True", params[2], 24))
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PromptPurchase_st") {
        playerAction("PromptPurchase", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ScoreLineFormat_tscsc") {
        playerAction("ScoreLineFormat", args {
            singleton("0", blockTag("Number Format", "Fixed", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION__SetBossBar__tttscsnsnsn") {
        playerAction(" SetBossBar ", args {
            singleton("0", blockTag("Bar Style", "Solid", params[0], 25))
            singleton("1", blockTag("Sky Effect", "None", params[1], 24))
            singleton("2", blockTag("Bar Color", "Purple", params[2], 26))
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetSkin_si") {
        playerAction("SetSkin", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SpectatorCollision_t") {
        playerAction("SpectatorCollision", args {
            singleton("0", blockTag("Spectator Collision", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetNameVisible_t") {
        playerAction("SetNameVisible", args {
            singleton("0", blockTag("Name Tag Visible", "Disable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetInvulTicks_sn") {
        playerAction("SetInvulTicks", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Mimic_tst") {
        playerAction("Mimic", args {
            singleton("0", blockTag("Remove Original Entity", "Enable", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetStingsStuck_sn") {
        playerAction("SetStingsStuck", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemoveScore_sc") {
        playerAction("RemoveScore", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetExhaustion_sn") {
        playerAction("SetExhaustion", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleCircle_spslsn") {
        playerAction("ParticleCircle", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayBlock_sbslslp1") {
        playerAction("DisplayBlock", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayBlock_sbslslp2p2") {
        playerAction("DisplayBlock", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayBlock_sbslslp3p3p3") {
        playerAction("DisplayBlock", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayBlock_sbslslpl") {
        playerAction("DisplayBlock", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RideEntity_tst") {
        playerAction("RideEntity", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RmWorldBorder_") {
        playerAction("RmWorldBorder", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ResourcePack_st") {
        playerAction("ResourcePack", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION__SetInvName__tp1") {
        playerAction(" SetInvName ", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION__SetInvName__tp2p2") {
        playerAction(" SetInvName ", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION__SetInvName__tp3p3p3") {
        playerAction(" SetInvName ", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION__SetInvName__tpl") {
        playerAction(" SetInvName ", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveExhaustion_sn") {
        playerAction("GiveExhaustion", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_Teleport_ttsl") {
        playerAction("Teleport", args {
            singleton("0", blockTag("Keep Current Rotation", "False", params[0], 26))
            singleton("1", blockTag("Keep Velocity", "False", params[1], 25))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetAllowPVP_t") {
        playerAction("SetAllowPVP", args {
            singleton("0", blockTag("PVP", "Disable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetVisualFire_t") {
        playerAction("SetVisualFire", args {
            singleton("0", blockTag("On Fire", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetDisguiseVisible_t") {
        playerAction("SetDisguiseVisible", args {
            singleton("0", blockTag("Disguise Visible", "Disable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisguiseShiftVert_sn") {
        playerAction("DisguiseShiftVert", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetArrowsStuck_sn") {
        playerAction("SetArrowsStuck", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GetItemCooldown_svsi") {
        playerAction("GetItemCooldown", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ReplaceItems_p1sisn") {
        playerAction("ReplaceItems", args {
            plural("0", listOf(params[0]))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ReplaceItems_p2p2sisn") {
        playerAction("ReplaceItems", args {
            plural("0", listOf(params[0], params[1]))
            singleton("1", params[2])
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ReplaceItems_p3p3p3sisn") {
        playerAction("ReplaceItems", args {
            plural("0", listOf(params[0], params[1], params[2]))
            singleton("1", params[3])
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ReplaceItems_plsisn") {
        playerAction("ReplaceItems", args {
            pluralListRef("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessage_ttt") {
        playerAction("SendMessage", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            singleton("1", blockTag("Text Value Merging", "Add spaces", params[1], 25))
            singleton("2", blockTag("Inherit Styles", "True", params[2], 24))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessage_tttp1") {
        playerAction("SendMessage", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            singleton("1", blockTag("Text Value Merging", "Add spaces", params[1], 25))
            singleton("2", blockTag("Inherit Styles", "True", params[2], 24))
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessage_tttp2p2") {
        playerAction("SendMessage", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            singleton("1", blockTag("Text Value Merging", "Add spaces", params[1], 25))
            singleton("2", blockTag("Inherit Styles", "True", params[2], 24))
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendMessage_tttpl") {
        playerAction("SendMessage", args {
            singleton("0", blockTag("Alignment Mode", "Regular", params[0], 26))
            singleton("1", blockTag("Text Value Merging", "Add spaces", params[1], 25))
            singleton("2", blockTag("Inherit Styles", "True", params[2], 24))
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetSlotItem_sisn") {
        playerAction("SetSlotItem", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlaySoundSeq_tp1snsl") {
        playerAction("PlaySoundSeq", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlaySoundSeq_tp2p2snsl") {
        playerAction("PlaySoundSeq", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
            singleton("3", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlaySoundSeq_tp3p3p3snsl") {
        playerAction("PlaySoundSeq", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
            singleton("3", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlaySoundSeq_tplsnsl") {
        playerAction("PlaySoundSeq", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_OpenTradeMenu_tst") {
        playerAction("OpenTradeMenu", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleLineA_spslslsnsn") {
        playerAction("ParticleLineA", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetItemCooldown_sisn") {
        playerAction("SetItemCooldown", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetPlayerWeather_t") {
        playerAction("SetPlayerWeather", args {
            singleton("0", blockTag("Weather", "Downfall", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetPostEffects_t") {
        playerAction("SetPostEffects", args {
            singleton("0", blockTag("Effect Mode", "Set", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetPostEffects_tp1") {
        playerAction("SetPostEffects", args {
            singleton("0", blockTag("Effect Mode", "Set", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetPostEffects_tp2p2") {
        playerAction("SetPostEffects", args {
            singleton("0", blockTag("Effect Mode", "Set", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetPostEffects_tpl") {
        playerAction("SetPostEffects", args {
            singleton("0", blockTag("Effect Mode", "Set", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetShoulder_tt") {
        playerAction("SetShoulder", args {
            singleton("0", blockTag("Shoulder", "Left", params[0], 26))
            singleton("1", blockTag("Type", "Remove", params[1], 25))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetAirTicks_sn") {
        playerAction("SetAirTicks", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayPickup_tstst") {
        playerAction("DisplayPickup", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetWorldBorder_slsnsn") {
        playerAction("SetWorldBorder", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetPlayerTime_sn") {
        playerAction("SetPlayerTime", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GiveFood_sn") {
        playerAction("GiveFood", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GivePotion_tttp1") {
        playerAction("GivePotion", args {
            singleton("0", blockTag("Show Icon", "True", params[0], 24))
            singleton("1", blockTag("Overwrite Effect", "True", params[1], 25))
            singleton("2", blockTag("Effect Particles", "Regular", params[2], 26))
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GivePotion_tttp2p2") {
        playerAction("GivePotion", args {
            singleton("0", blockTag("Show Icon", "True", params[0], 24))
            singleton("1", blockTag("Overwrite Effect", "True", params[1], 25))
            singleton("2", blockTag("Effect Particles", "Regular", params[2], 26))
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GivePotion_tttp3p3p3") {
        playerAction("GivePotion", args {
            singleton("0", blockTag("Show Icon", "True", params[0], 24))
            singleton("1", blockTag("Overwrite Effect", "True", params[1], 25))
            singleton("2", blockTag("Effect Particles", "Regular", params[2], 26))
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_GivePotion_tttpl") {
        playerAction("GivePotion", args {
            singleton("0", blockTag("Show Icon", "True", params[0], 24))
            singleton("1", blockTag("Overwrite Effect", "True", params[1], 25))
            singleton("2", blockTag("Effect Particles", "Regular", params[2], 26))
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemoveItems_p1") {
        playerAction("RemoveItems", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemoveItems_p2p2") {
        playerAction("RemoveItems", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemoveItems_p3p3p3") {
        playerAction("RemoveItems", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RemoveItems_pl") {
        playerAction("RemoveItems", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_BoostElytra_si") {
        playerAction("BoostElytra", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SaveInv_") {
        playerAction("SaveInv", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_OpenBook_si") {
        playerAction("OpenBook", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetHealth_sn") {
        playerAction("SetHealth", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_BlockDisguise_sbsc") {
        playerAction("BlockDisguise", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_RollbackBlocks_sn") {
        playerAction("RollbackBlocks", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetCollidable_t") {
        playerAction("SetCollidable", args {
            singleton("0", blockTag("Collision", "Disable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_LaunchFwd_ttsn") {
        playerAction("LaunchFwd", args {
            singleton("0", blockTag("Add to Current Velocity", "True", params[0], 25))
            singleton("1", blockTag("Launch Axis", "Pitch and Yaw", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetFallDistance_sn") {
        playerAction("SetFallDistance", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_CreativeMode_") {
        playerAction("CreativeMode", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_AttackAnimation_t") {
        playerAction("AttackAnimation", args {
            singleton("0", blockTag("Animation Arm", "Swing main arm", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_DisplayHologram_slsc") {
        playerAction("DisplayHologram", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION__SetAbsorption__sn") {
        playerAction(" SetAbsorption ", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ShowInv_p1") {
        playerAction("ShowInv", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ShowInv_p2p2") {
        playerAction("ShowInv", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ShowInv_p3p3p3") {
        playerAction("ShowInv", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ShowInv_pl") {
        playerAction("ShowInv", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetFoodLevel_sn") {
        playerAction("SetFoodLevel", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_PlayerDisguise_scsi") {
        playerAction("PlayerDisguise", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SetSaturation_sn") {
        playerAction("SetSaturation", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_SendTitle_scscsnsnsn") {
        playerAction("SendTitle", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ScoreDefFormat_tsc") {
        playerAction("ScoreDefFormat", args {
            singleton("0", blockTag("Number Format", "Fixed", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_StopSound_t") {
        playerAction("StopSound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_StopSound_tp1") {
        playerAction("StopSound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_StopSound_tp2p2") {
        playerAction("StopSound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_StopSound_tpl") {
        playerAction("StopSound", args {
            singleton("0", blockTag("Sound Source", "Master", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_HealthAttribute_ttsn") {
        playerAction("HealthAttribute", args {
            singleton("0", blockTag("Attribute", "Maximum health", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.PLAYER_ACTION_ParticleLine_spslslsn") {
        playerAction("ParticleLine", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_Adjacent_tttsvsl") {
        this.repeat("Adjacent", args {
            singleton("0", blockTag("Change Location Rotation", "False", params[0], 24))
            singleton("1", blockTag("Include Origin Block", "False", params[1], 25))
            singleton("2", blockTag("Pattern", "Adjacent (6 blocks)", params[2], 26))
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_Path_tsvp1sn") {
        this.repeat("Path", args {
            singleton("0", blockTag("Rotate Location", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_Path_tsvp2p2sn") {
        this.repeat("Path", args {
            singleton("0", blockTag("Rotate Location", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
            singleton("3", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_Path_tsvp3p3p3sn") {
        this.repeat("Path", args {
            singleton("0", blockTag("Rotate Location", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
            singleton("3", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_Path_tsvplsn") {
        this.repeat("Path", args {
            singleton("0", blockTag("Rotate Location", "False", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_Multiple_svsn") {
        this.repeat("Multiple", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_Grid_svslsl") {
        this.repeat("Grid", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_DoWhile_") {
        this.repeat("DoWhile", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_While_") {
        this.repeat("While", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_ForEach_tsvsl") {
        this.repeat("ForEach", args {
            singleton("0", blockTag("Allow List Changes", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_Sphere_tsvslsnsn") {
        this.repeat("Sphere", args {
            singleton("0", blockTag("Point Locations Inwards", "False", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_Forever_") {
        this.repeat("Forever", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT__Range__svsnsnsn") {
        this.repeat(" Range ", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.REPEAT_ForEachEntry_svsvsd") {
        this.repeat("ForEachEntry", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DispRotationEuler_tv0sv") {
        entityAction("DispRotationEuler", args {
            singleton("0", blockTag("Rotation Type", "Left Rotation", params[0], 26))
            choice("1", 0, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DispRotationEuler_tv1snsnsn") {
        entityAction("DispRotationEuler", args {
            singleton("0", blockTag("Rotation Type", "Left Rotation", params[0], 26))
            choice("1", 1, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            singleton("2", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MannequinLayers_ttttttt") {
        entityAction("MannequinLayers", args {
            singleton("0", blockTag("Cape Layer", "Visible", params[0], 26))
            singleton("1", blockTag("Jacket Layer", "Visible", params[1], 25))
            singleton("2", blockTag("Left Sleeve Layer", "Visible", params[2], 24))
            singleton("3", blockTag("Right Sleeve Layer", "Visible", params[3], 23))
            singleton("4", blockTag("Left Pants Layer", "Visible", params[4], 22))
            singleton("5", blockTag("Right Pants Layer", "Visible", params[5], 21))
            singleton("6", blockTag("Hat Layer", "Visible", params[6], 20))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Shear_") {
        entityAction("Shear", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetVelocity_tsv") {
        entityAction("SetVelocity", args {
            singleton("0", blockTag("Add to Current Velocity", "False", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetGlowSquidDark_sn") {
        entityAction("SetGlowSquidDark", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DispRotAxisAngle_tsvsn") {
        entityAction("DispRotAxisAngle", args {
            singleton("0", blockTag("Rotation Type", "Left Rotation", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Damage_tsnst") {
        entityAction("Damage", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetMobSitting_t") {
        entityAction("SetMobSitting", args {
            singleton("0", blockTag("Is Sitting", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SendAnimation_t") {
        entityAction("SendAnimation", args {
            singleton("0", blockTag("Animation Type", "Hurt animation", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetWardenAnger_tsnst") {
        entityAction("SetWardenAnger", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetHorsePattern_tt") {
        entityAction("SetHorsePattern", args {
            singleton("0", blockTag("Horse Color", "Flaxen chestnut", params[0], 25))
            singleton("1", blockTag("Horse Markings", "Stockings and blaze", params[1], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Heal_sn") {
        entityAction("Heal", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetPandaSadTicks_sn") {
        entityAction("SetPandaSadTicks", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_OxidizeTicksLeft_") {
        entityAction("OxidizeTicksLeft", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetDyeColor_t") {
        entityAction("SetDyeColor", args {
            singleton("0", blockTag("Dye", "White", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_LaunchUp_tsn") {
        entityAction("LaunchUp", args {
            singleton("0", blockTag("Add to Current Velocity", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetAge_tsn") {
        entityAction("SetAge", args {
            singleton("0", blockTag("Age Lock", "Don't change", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION__SetName__tsc") {
        entityAction(" SetName ", args {
            singleton("0", blockTag("Name Tag Visibility", "Always", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetArmsRaised_t") {
        entityAction("SetArmsRaised", args {
            singleton("0", blockTag("Arms Raised", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetInvulnerable_t") {
        entityAction("SetInvulnerable", args {
            singleton("0", blockTag("Invulnerable", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetFriction_t") {
        entityAction("SetFriction", args {
            singleton("0", blockTag("Friction Type", "No Friction", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetPickupDelay_sn") {
        entityAction("SetPickupDelay", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MannequinHand_t") {
        entityAction("MannequinHand", args {
            singleton("0", blockTag("Main Hand", "Left Hand", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MiscAttribute_ttsn") {
        entityAction("MiscAttribute", args {
            singleton("0", blockTag("Attribute", "Scale", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetCreeperPower_sn") {
        entityAction("SetCreeperPower", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetMarker_t") {
        entityAction("SetMarker", args {
            singleton("0", blockTag("Marker", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_RemoveCustomTag_st") {
        entityAction("RemoveCustomTag", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetAbsorption_sn") {
        entityAction("SetAbsorption", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_CreeperCharged_t") {
        entityAction("CreeperCharged", args {
            singleton("0", blockTag("Charged", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetFireTicks_sn") {
        entityAction("SetFireTicks", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_CombatAttribute_ttsn") {
        entityAction("CombatAttribute", args {
            singleton("0", blockTag("Attribute", "Attack damage", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Jump_") {
        entityAction("Jump", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MannequinDesc_sc") {
        entityAction("MannequinDesc", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_BDisplayBlock_sbp1") {
        entityAction("BDisplayBlock", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_BDisplayBlock_sbp2p2") {
        entityAction("BDisplayBlock", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_BDisplayBlock_sbp3p3p3") {
        entityAction("BDisplayBlock", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_BDisplayBlock_sbpl") {
        entityAction("BDisplayBlock", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetFireworkTicks_sn") {
        entityAction("SetFireworkTicks", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetFreezeTicks_tsn") {
        entityAction("SetFreezeTicks", args {
            singleton("0", blockTag("Ticking Locked", "Disable", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDisplaySeeThru_t") {
        entityAction("TDisplaySeeThru", args {
            singleton("0", blockTag("See-through", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetGliding_t") {
        entityAction("SetGliding", args {
            singleton("0", blockTag("Gliding", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetRotation_snsn") {
        entityAction("SetRotation", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_VillagerHeadAnim_") {
        entityAction("VillagerHeadAnim", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetPandaRolling_t") {
        entityAction("SetPandaRolling", args {
            singleton("0", blockTag("Roll Type", "Roll", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetFishPattern_ttt") {
        entityAction("SetFishPattern", args {
            singleton("0", blockTag("Pattern Color", "White", params[0], 24))
            singleton("1", blockTag("Body Color", "White", params[1], 25))
            singleton("2", blockTag("Pattern", "Kob", params[2], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetTemperature_t") {
        entityAction("SetTemperature", args {
            singleton("0", blockTag("Temperature Type", "Temperate", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetWolfType_t") {
        entityAction("SetWolfType", args {
            singleton("0", blockTag("Wolf Type", "Ashen", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DispInterpolation_snsn") {
        entityAction("DispInterpolation", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION__SetEquipment__tsi") {
        entityAction(" SetEquipment ", args {
            singleton("0", blockTag("Equipment Slot", "Main hand", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetEndermanBlock_sb") {
        entityAction("SetEndermanBlock", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MannequinMovable_t") {
        entityAction("MannequinMovable", args {
            singleton("0", blockTag("Movable", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_LaunchToward_ttslsn") {
        entityAction("LaunchToward", args {
            singleton("0", blockTag("Add to Current Velocity", "True", params[0], 25))
            singleton("1", blockTag("Ignore Distance", "False", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetArmor_v0sl") {
        entityAction("SetArmor", args {
            choice("0", 0, args {
            
            singleton("0", params[0])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetArmor_v1sisisisi") {
        entityAction("SetArmor", args {
            choice("0", 1, args {
            
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_GetCustomTag_svst") {
        entityAction("GetCustomTag", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_InteractionSize_snsn") {
        entityAction("InteractionSize", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_FaceLocation_tsl") {
        entityAction("FaceLocation", args {
            singleton("0", blockTag("Face Direction", "Toward location", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetCatType_t") {
        entityAction("SetCatType", args {
            singleton("0", blockTag("Skin Type", "Tabby", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetArrowDamage_sn") {
        entityAction("SetArrowDamage", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayScale_v0sv") {
        entityAction("DisplayScale", args {
            choice("0", 0, args {
            
            singleton("0", params[0])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayScale_v1snsnsn") {
        entityAction("DisplayScale", args {
            choice("0", 1, args {
            
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDisplayAlign_t") {
        entityAction("TDisplayAlign", args {
            singleton("0", blockTag("Text Alignment", "Center", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_LaunchProj_spslscsnsn") {
        entityAction("LaunchProj", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayBillboard_t") {
        entityAction("DisplayBillboard", args {
            singleton("0", blockTag("Billboard Type", "Fixed", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Tame_st") {
        entityAction("Tame", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetGoatScreaming_t") {
        entityAction("SetGoatScreaming", args {
            singleton("0", blockTag("Screams", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetBeeStinger_t") {
        entityAction("SetBeeStinger", args {
            singleton("0", blockTag("Has Stinger", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_RestockTrades_") {
        entityAction("RestockTrades", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MobDisguise_sssc") {
        entityAction("MobDisguise", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetMinecartBlock_sbsn") {
        entityAction("SetMinecartBlock", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_FoxSleeping_t") {
        entityAction("FoxSleeping", args {
            singleton("0", blockTag("Sleeping", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_LockDisgRotation_ttsnsn") {
        entityAction("LockDisgRotation", args {
            singleton("0", blockTag("Pitch", "No Change", params[0], 25))
            singleton("1", blockTag("Yaw", "No Change", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetEquipment_tsi") {
        entityAction("SetEquipment", args {
            singleton("0", blockTag("Equipment Slot", "Main hand", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetSilenced_t") {
        entityAction("SetSilenced", args {
            singleton("0", blockTag("Silenced", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetBeeNectar_t") {
        entityAction("SetBeeNectar", args {
            singleton("0", blockTag("Has Nectar", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_AttachLead_tv0st") {
        entityAction("AttachLead", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 0, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_AttachLead_tv1sl") {
        entityAction("AttachLead", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 1, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_RemovePotion_p1") {
        entityAction("RemovePotion", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_RemovePotion_p2p2") {
        entityAction("RemovePotion", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_RemovePotion_p3p3p3") {
        entityAction("RemovePotion", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_RemovePotion_pl") {
        entityAction("RemovePotion", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_ShearSheep_") {
        entityAction("ShearSheep", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_ArmorStandSlots_tt") {
        entityAction("ArmorStandSlots", args {
            singleton("0", blockTag("Interactions", "Take, swap or place item", params[0], 25))
            singleton("1", blockTag("Equipment Slot", "All", params[1], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetAllayDancing_t") {
        entityAction("SetAllayDancing", args {
            singleton("0", blockTag("Dancing", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetRabbitType_t") {
        entityAction("SetRabbitType", args {
            singleton("0", blockTag("Skin Type", "Brown", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetSize_sn") {
        entityAction("SetSize", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetAngry_t") {
        entityAction("SetAngry", args {
            singleton("0", blockTag("Angry", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Undisguise_") {
        entityAction("Undisguise", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetDeathDrops_t") {
        entityAction("SetDeathDrops", args {
            singleton("0", blockTag("Has Death Drops", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetPersistent_t") {
        entityAction("SetPersistent", args {
            singleton("0", blockTag("Persistent", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_ProjectileItem_si") {
        entityAction("ProjectileItem", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetNameColor_t") {
        entityAction("SetNameColor", args {
            singleton("0", blockTag("Name Color", "Black", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetCarryingChest_t") {
        entityAction("SetCarryingChest", args {
            singleton("0", blockTag("Carrying Chest", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetParrotColor_t") {
        entityAction("SetParrotColor", args {
            singleton("0", blockTag("Parrot Color", "Red", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DispTranslation_v0sv") {
        entityAction("DispTranslation", args {
            choice("0", 0, args {
            
            singleton("0", params[0])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DispTranslation_v1snsnsn") {
        entityAction("DispTranslation", args {
            choice("0", 1, args {
            
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Remove_") {
        entityAction("Remove", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDispBackground_stsn") {
        entityAction("TDispBackground", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayCullingSize_snsn") {
        entityAction("DisplayCullingSize", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetSheepSheared_t") {
        entityAction("SetSheepSheared", args {
            singleton("0", blockTag("Sheared", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetAxolotlColor_t") {
        entityAction("SetAxolotlColor", args {
            singleton("0", blockTag("Axolotl Color", "Pink", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_GetAllEntityTags_sv") {
        entityAction("GetAllEntityTags", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_AttackEntity_tst") {
        entityAction("AttackEntity", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetAI_t") {
        entityAction("SetAI", args {
            singleton("0", blockTag("AI", "None", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetWaxed_t") {
        entityAction("SetWaxed", args {
            singleton("0", blockTag("Waxed", "True", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_KBAttribute_ttsn") {
        entityAction("KBAttribute", args {
            singleton("0", blockTag("Attribute", "Knockback resistance", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MovementAttribute_ttsn") {
        entityAction("MovementAttribute", args {
            singleton("0", blockTag("Attribute", "Walking speed", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetRiptiding_t") {
        entityAction("SetRiptiding", args {
            singleton("0", blockTag("Riptiding", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetArrowNoClip_t") {
        entityAction("SetArrowNoClip", args {
            singleton("0", blockTag("Has NoClip", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_FallingAttribute_ttsn") {
        entityAction("FallingAttribute", args {
            singleton("0", blockTag("Attribute", "Gravity", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetProjSource_tst") {
        entityAction("SetProjSource", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetFoxLeaping_t") {
        entityAction("SetFoxLeaping", args {
            singleton("0", blockTag("Leaping", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetPandaGene_tt") {
        entityAction("SetPandaGene", args {
            singleton("0", blockTag("Set Gene", "Both", params[0], 25))
            singleton("1", blockTag("Gene Type", "Aggressive", params[1], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetOxidization_t") {
        entityAction("SetOxidization", args {
            singleton("0", blockTag("Oxidization", "Unaffected", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetMaxHealth_tsn") {
        entityAction("SetMaxHealth", args {
            singleton("0", blockTag("Heal Mob to Max Health", "False", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetFishingTime_sn") {
        entityAction("SetFishingTime", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_ClrVillagerTrades_") {
        entityAction("ClrVillagerTrades", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_EndCrystalBeam_sl") {
        entityAction("EndCrystalBeam", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_FrogEat_tst") {
        entityAction("FrogEat", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetSalmonType_t") {
        entityAction("SetSalmonType", args {
            singleton("0", blockTag("Salmon Type", "Medium", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayBrightness_snsn") {
        entityAction("DisplayBrightness", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_IgniteMob_") {
        entityAction("IgniteMob", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetProfession_tt") {
        entityAction("SetProfession", args {
            singleton("0", blockTag("Retain Trades", "False", params[0], 25))
            singleton("1", blockTag("Profession", "Armorer", params[1], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetTradeUses_snsnsn") {
        entityAction("SetTradeUses", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_ClearPotions_") {
        entityAction("ClearPotions", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_ArmorStandParts_tt") {
        entityAction("ArmorStandParts", args {
            singleton("0", blockTag("Arms", "Enable", params[0], 25))
            singleton("1", blockTag("Base Plate", "Enable", params[1], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION__SetNameVisible__t") {
        entityAction(" SetNameVisible ", args {
            singleton("0", blockTag("Name Tag Visibility", "Always", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetTarget_tst") {
        entityAction("SetTarget", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDisplayShadow_t") {
        entityAction("TDisplayShadow", args {
            singleton("0", blockTag("Text Shadow", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetInvulTicks_sn") {
        entityAction("SetInvulTicks", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MannequinSkin_si") {
        entityAction("MannequinSkin", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetShulkerPeek_tsn") {
        entityAction("SetShulkerPeek", args {
            singleton("0", blockTag("Is Silent", "Enable", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION__SetPose__t") {
        entityAction(" SetPose ", args {
            singleton("0", blockTag("Pose", "Standing", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetRearing_t") {
        entityAction("SetRearing", args {
            singleton("0", blockTag("Rearing", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetCloudRadius_snsn") {
        entityAction("SetCloudRadius", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetGravity_t") {
        entityAction("SetGravity", args {
            singleton("0", blockTag("Gravity", "Disable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Mimic_tst") {
        entityAction("Mimic", args {
            singleton("0", blockTag("Remove Original Entity", "Enable", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DispTPDuration_sn") {
        entityAction("DispTPDuration", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetWitherInvul_sn") {
        entityAction("SetWitherInvul", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetArrowPierce_sn") {
        entityAction("SetArrowPierce", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayShadow_snsn") {
        entityAction("DisplayShadow", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_InteractResponse_t") {
        entityAction("InteractResponse", args {
            singleton("0", blockTag("Responsive", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_UseItem_tt") {
        entityAction("UseItem", args {
            singleton("0", blockTag("Hand", "Main Hand", params[0], 25))
            singleton("1", blockTag("Use Item", "Enable", params[1], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_RideEntity_tst") {
        entityAction("RideEntity", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayMatrix_p1") {
        entityAction("DisplayMatrix", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayMatrix_p2p2") {
        entityAction("DisplayMatrix", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayMatrix_p3p3p3") {
        entityAction("DisplayMatrix", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayMatrix_pl") {
        entityAction("DisplayMatrix", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetWolfSoundType_t") {
        entityAction("SetWolfSoundType", args {
            singleton("0", blockTag("Wolf Sound Type", "Angry", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SnifferState_t") {
        entityAction("SnifferState", args {
            singleton("0", blockTag("Behavior", "Idle", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Teleport_tsl") {
        entityAction("Teleport", args {
            singleton("0", blockTag("Keep Current Rotation", "False", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayGlowColor_st") {
        entityAction("DisplayGlowColor", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetVisualFire_t") {
        entityAction("SetVisualFire", args {
            singleton("0", blockTag("On Fire", "True", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisguiseShiftVert_sn") {
        entityAction("DisguiseShiftVert", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_AttachFirework_tst") {
        entityAction("AttachFirework", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetSaddle_t") {
        entityAction("SetSaddle", args {
            singleton("0", blockTag("Saddle", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetBulletTarget_tst") {
        entityAction("SetBulletTarget", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDisplayLineWidth_sn") {
        entityAction("TDisplayLineWidth", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_RemVillagerTrade_sn") {
        entityAction("RemVillagerTrade", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetDragonPhase_t") {
        entityAction("SetDragonPhase", args {
            singleton("0", blockTag("Phase", "Flying", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetLlamaColor_t") {
        entityAction("SetLlamaColor", args {
            singleton("0", blockTag("Llama Color", "Brown", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetVillagerBiome_t") {
        entityAction("SetVillagerBiome", args {
            singleton("0", blockTag("Biome", "Desert", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetCreeperFuse_sn") {
        entityAction("SetCreeperFuse", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetBaby_t") {
        entityAction("SetBaby", args {
            singleton("0", blockTag("Baby", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MooshroomType_t") {
        entityAction("MooshroomType", args {
            singleton("0", blockTag("Mooshroom Variant", "Red", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetInvisible_t") {
        entityAction("SetInvisible", args {
            singleton("0", blockTag("Invisible", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SheepEat_") {
        entityAction("SheepEat", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetCatResting_t") {
        entityAction("SetCatResting", args {
            singleton("0", blockTag("Resting", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_GivePotion_ttp1") {
        entityAction("GivePotion", args {
            singleton("0", blockTag("Overwrite Effect", "True", params[0], 25))
            singleton("1", blockTag("Effect Particles", "Regular", params[1], 26))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_GivePotion_ttp2p2") {
        entityAction("GivePotion", args {
            singleton("0", blockTag("Overwrite Effect", "True", params[0], 25))
            singleton("1", blockTag("Effect Particles", "Regular", params[1], 26))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_GivePotion_ttp3p3p3") {
        entityAction("GivePotion", args {
            singleton("0", blockTag("Overwrite Effect", "True", params[0], 25))
            singleton("1", blockTag("Effect Particles", "Regular", params[1], 26))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_GivePotion_ttpl") {
        entityAction("GivePotion", args {
            singleton("0", blockTag("Overwrite Effect", "True", params[0], 25))
            singleton("1", blockTag("Effect Particles", "Regular", params[1], 26))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetGoatHorns_tt") {
        entityAction("SetGoatHorns", args {
            singleton("0", blockTag("Left Horn", "No Change", params[0], 25))
            singleton("1", blockTag("Right Horn", "No Change", params[1], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetGlowing_t") {
        entityAction("SetGlowing", args {
            singleton("0", blockTag("Glowing", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetPandaOnBack_t") {
        entityAction("SetPandaOnBack", args {
            singleton("0", blockTag("On Its Back", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_IDisplayModelType_t") {
        entityAction("IDisplayModelType", args {
            singleton("0", blockTag("Model Type", "None", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetHealth_sn") {
        entityAction("SetHealth", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_BlockDisguise_sbsc") {
        entityAction("BlockDisguise", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_AddVillagerTrade_sisisisn") {
        entityAction("AddVillagerTrade", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetCollidable_t") {
        entityAction("SetCollidable", args {
            singleton("0", blockTag("Collision", "Disable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_ArmorStandPose_tv0sv") {
        entityAction("ArmorStandPose", args {
            singleton("0", blockTag("Armor Stand Part", "Head", params[0], 26))
            choice("1", 0, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_ArmorStandPose_tv2snsnsn") {
        entityAction("ArmorStandPose", args {
            singleton("0", blockTag("Armor Stand Part", "Head", params[0], 26))
            choice("1", 2, args {
            
            singleton("0", params[1])
            singleton("1", params[2])
            singleton("2", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_LaunchFwd_ttsn") {
        entityAction("LaunchFwd", args {
            singleton("0", blockTag("Add to Current Velocity", "True", params[0], 25))
            singleton("1", blockTag("Launch Axis", "Pitch and Yaw", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetFallDistance_sn") {
        entityAction("SetFallDistance", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetArrowCritical_t") {
        entityAction("SetArrowCritical", args {
            singleton("0", blockTag("Critical", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_MoveToLoc_slsn") {
        entityAction("MoveToLoc", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDisplayOpacity_sn") {
        entityAction("TDisplayOpacity", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_IDisplayItem_si") {
        entityAction("IDisplayItem", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_AttackAnimation_t") {
        entityAction("AttackAnimation", args {
            singleton("0", blockTag("Animation Arm", "Swing main arm", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SnowmanPumpkin_t") {
        entityAction("SnowmanPumpkin", args {
            singleton("0", blockTag("Pumpkin", "Disable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetCustomTag_stsn") {
        entityAction("SetCustomTag", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_DisplayViewRange_sn") {
        entityAction("DisplayViewRange", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_PlayerDisguise_scsi") {
        entityAction("PlayerDisguise", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetItem_si") {
        entityAction("SetItem", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetVillagerTrade_snsisisisn") {
        entityAction("SetVillagerTrade", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Explode_") {
        entityAction("Explode", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetDigging_t") {
        entityAction("SetDigging", args {
            singleton("0", blockTag("Digging Type", "Emerge", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetArrowHitSound_ss") {
        entityAction("SetArrowHitSound", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetVexCharging_t") {
        entityAction("SetVexCharging", args {
            singleton("0", blockTag("Charging", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetVillagerExp_sn") {
        entityAction("SetVillagerExp", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetCelebrating_t") {
        entityAction("SetCelebrating", args {
            singleton("0", blockTag("Celebrate", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDisplayText_ttp1") {
        entityAction("TDisplayText", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDisplayText_ttp2p2") {
        entityAction("TDisplayText", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDisplayText_ttp3p3p3") {
        entityAction("TDisplayText", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_TDisplayText_ttpl") {
        entityAction("TDisplayText", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetHorseJump_sn") {
        entityAction("SetHorseJump", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_HealthAttribute_ttsn") {
        entityAction("HealthAttribute", args {
            singleton("0", blockTag("Attribute", "Maximum health", params[0], 25))
            singleton("1", blockTag("Value Type", "Direct", params[1], 26))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_Ram_tst") {
        entityAction("Ram", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.ENTITY_ACTION_SetFoxType_t") {
        entityAction("SetFoxType", args {
            singleton("0", blockTag("Fox Type", "Red", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasRoomForItem_ttp1") {
        ifPlayer("HasRoomForItem", args {
            singleton("0", blockTag("Check Mode", "Has Room for Any Item", params[0], 26))
            singleton("1", blockTag("Checked Slots", "Main inventory", params[1], 25))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasRoomForItem_ttp2p2") {
        ifPlayer("HasRoomForItem", args {
            singleton("0", blockTag("Check Mode", "Has Room for Any Item", params[0], 26))
            singleton("1", blockTag("Checked Slots", "Main inventory", params[1], 25))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasRoomForItem_ttp3p3p3") {
        ifPlayer("HasRoomForItem", args {
            singleton("0", blockTag("Check Mode", "Has Room for Any Item", params[0], 26))
            singleton("1", blockTag("Checked Slots", "Main inventory", params[1], 25))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasRoomForItem_ttpl") {
        ifPlayer("HasRoomForItem", args {
            singleton("0", blockTag("Check Mode", "Has Room for Any Item", params[0], 26))
            singleton("1", blockTag("Checked Slots", "Main inventory", params[1], 25))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsUsingItem_p1") {
        ifPlayer("IsUsingItem", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsUsingItem_p2p2") {
        ifPlayer("IsUsingItem", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsUsingItem_p3p3p3") {
        ifPlayer("IsUsingItem", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsUsingItem_pl") {
        ifPlayer("IsUsingItem", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasItem_tp1") {
        ifPlayer("HasItem", args {
            singleton("0", blockTag("Check Mode", "Has Any Item", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasItem_tp2p2") {
        ifPlayer("HasItem", args {
            singleton("0", blockTag("Check Mode", "Has Any Item", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasItem_tp3p3p3") {
        ifPlayer("HasItem", args {
            singleton("0", blockTag("Check Mode", "Has Any Item", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasItem_tpl") {
        ifPlayer("HasItem", args {
            singleton("0", blockTag("Check Mode", "Has Any Item", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsWearing_tp1") {
        ifPlayer("IsWearing", args {
            singleton("0", blockTag("Check Mode", "Is Wearing Some", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsWearing_tp2p2") {
        ifPlayer("IsWearing", args {
            singleton("0", blockTag("Check Mode", "Is Wearing Some", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsWearing_tp3p3p3") {
        ifPlayer("IsWearing", args {
            singleton("0", blockTag("Check Mode", "Is Wearing Some", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsWearing_tpl") {
        ifPlayer("IsWearing", args {
            singleton("0", blockTag("Check Mode", "Is Wearing Some", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsNear_tp1sn") {
        ifPlayer("IsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsNear_tp2p2sn") {
        ifPlayer("IsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsNear_tp3p3p3sn") {
        ifPlayer("IsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsNear_tplsn") {
        ifPlayer("IsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_CursorItem_p1") {
        ifPlayer("CursorItem", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_CursorItem_p2p2") {
        ifPlayer("CursorItem", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_CursorItem_p3p3p3") {
        ifPlayer("CursorItem", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_CursorItem_pl") {
        ifPlayer("CursorItem", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_SlotEquals_sn") {
        ifPlayer("SlotEquals", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p1p1") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0]))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p1p2p2") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0]))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p1p3p3p3") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0]))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p1pl") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0]))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p2p2p1") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0], params[1]))
            plural("1", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p2p2p2p2") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0], params[1]))
            plural("1", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p2p2p3p3p3") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0], params[1]))
            plural("1", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p2p2pl") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0], params[1]))
            pluralListRef("1", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p3p3p3p1") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0], params[1], params[2]))
            plural("1", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p3p3p3p2p2") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0], params[1], params[2]))
            plural("1", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p3p3p3p3p3p3") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0], params[1], params[2]))
            plural("1", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_p3p3p3pl") {
        ifPlayer("MenuSlotEquals", args {
            plural("0", listOf(params[0], params[1], params[2]))
            pluralListRef("1", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_plp1") {
        ifPlayer("MenuSlotEquals", args {
            pluralListRef("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_plp2p2") {
        ifPlayer("MenuSlotEquals", args {
            pluralListRef("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_plp3p3p3") {
        ifPlayer("MenuSlotEquals", args {
            pluralListRef("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MenuSlotEquals_plpl") {
        ifPlayer("MenuSlotEquals", args {
            pluralListRef("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasPermission_t") {
        ifPlayer("HasPermission", args {
            singleton("0", blockTag("Permission", "Developer or builder", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__IsRiding__tv0p1") {
        ifPlayer(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 0, args {
            
            plural("0", listOf(params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__IsRiding__tv0p2p2") {
        ifPlayer(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 0, args {
            
            plural("0", listOf(params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__IsRiding__tv0p3p3p3") {
        ifPlayer(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 0, args {
            
            plural("0", listOf(params[1], params[2], params[3]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__IsRiding__tv0pl") {
        ifPlayer(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 0, args {
            
            pluralListRef("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__IsRiding__tv1p1") {
        ifPlayer(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 1, args {
            
            plural("0", listOf(params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__IsRiding__tv1p2p2") {
        ifPlayer(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 1, args {
            
            plural("0", listOf(params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__IsRiding__tv1p3p3p3") {
        ifPlayer(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 1, args {
            
            plural("0", listOf(params[1], params[2], params[3]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__IsRiding__tv1pl") {
        ifPlayer(" IsRiding ", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            choice("1", 1, args {
            
            pluralListRef("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MainHandEquals_t") {
        ifPlayer("MainHandEquals", args {
            singleton("0", blockTag("Main Hand", "Left Hand", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsSneaking_") {
        ifPlayer("IsSneaking", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_MovementKey_ttttttt") {
        ifPlayer("MovementKey", args {
            singleton("0", blockTag("Forward (W)", "Don't check", params[0], 20))
            singleton("1", blockTag("Backward (S)", "Don't check", params[1], 21))
            singleton("2", blockTag("Left (A)", "Don't check", params[2], 22))
            singleton("3", blockTag("Right (D)", "Don't check", params[3], 23))
            singleton("4", blockTag("Jump (Space)", "Don't check", params[4], 24))
            singleton("5", blockTag("Sneak (Left Shift)", "Don't check", params[5], 25))
            singleton("6", blockTag("Sprint (Left Control)", "Don't check", params[6], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsFlying_") {
        ifPlayer("IsFlying", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_InvOpen_t") {
        ifPlayer("InvOpen", args {
            singleton("0", blockTag("Inventory Type", "Any Inventory", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__NoItemCooldown__p1") {
        ifPlayer(" NoItemCooldown ", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__NoItemCooldown__p2p2") {
        ifPlayer(" NoItemCooldown ", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__NoItemCooldown__p3p3p3") {
        ifPlayer(" NoItemCooldown ", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__NoItemCooldown__pl") {
        ifPlayer(" NoItemCooldown ", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p1p1") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0]))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p1p2p2") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0]))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p1p3p3p3") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0]))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p1pl") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0]))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p2p2p1") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0], params[1]))
            plural("1", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p2p2p2p2") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0], params[1]))
            plural("1", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p2p2p3p3p3") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0], params[1]))
            plural("1", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p2p2pl") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0], params[1]))
            pluralListRef("1", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p3p3p3p1") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0], params[1], params[2]))
            plural("1", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p3p3p3p2p2") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0], params[1], params[2]))
            plural("1", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p3p3p3p3p3p3") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0], params[1], params[2]))
            plural("1", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_p3p3p3pl") {
        ifPlayer("HasSlotItem", args {
            plural("0", listOf(params[0], params[1], params[2]))
            pluralListRef("1", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_plp1") {
        ifPlayer("HasSlotItem", args {
            pluralListRef("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_plp2p2") {
        ifPlayer("HasSlotItem", args {
            pluralListRef("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_plp3p3p3") {
        ifPlayer("HasSlotItem", args {
            pluralListRef("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasSlotItem_plpl") {
        ifPlayer("HasSlotItem", args {
            pluralListRef("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsSprinting_") {
        ifPlayer("IsSprinting", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsGliding_") {
        ifPlayer("IsGliding", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsLookingAt_tv0p1sn") {
        ifPlayer("IsLookingAt", args {
            singleton("0", blockTag("Fluid Mode", "Ignore fluids", params[0], 26))
            choice("1", 0, args {
            
            plural("0", listOf(params[1]))
            singleton("1", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsLookingAt_tv0p2p2sn") {
        ifPlayer("IsLookingAt", args {
            singleton("0", blockTag("Fluid Mode", "Ignore fluids", params[0], 26))
            choice("1", 0, args {
            
            plural("0", listOf(params[1], params[2]))
            singleton("1", params[3])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsLookingAt_tv0p3p3p3sn") {
        ifPlayer("IsLookingAt", args {
            singleton("0", blockTag("Fluid Mode", "Ignore fluids", params[0], 26))
            choice("1", 0, args {
            
            plural("0", listOf(params[1], params[2], params[3]))
            singleton("1", params[4])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsLookingAt_tv0plsn") {
        ifPlayer("IsLookingAt", args {
            singleton("0", blockTag("Fluid Mode", "Ignore fluids", params[0], 26))
            choice("1", 0, args {
            
            pluralListRef("0", params[1])
            singleton("1", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsLookingAt_tv1p1") {
        ifPlayer("IsLookingAt", args {
            singleton("0", blockTag("Fluid Mode", "Ignore fluids", params[0], 26))
            choice("1", 1, args {
            
            plural("0", listOf(params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsLookingAt_tv1p2p2") {
        ifPlayer("IsLookingAt", args {
            singleton("0", blockTag("Fluid Mode", "Ignore fluids", params[0], 26))
            choice("1", 1, args {
            
            plural("0", listOf(params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsLookingAt_tv1p3p3p3") {
        ifPlayer("IsLookingAt", args {
            singleton("0", blockTag("Fluid Mode", "Ignore fluids", params[0], 26))
            choice("1", 1, args {
            
            plural("0", listOf(params[1], params[2], params[3]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsLookingAt_tv1pl") {
        ifPlayer("IsLookingAt", args {
            singleton("0", blockTag("Fluid Mode", "Ignore fluids", params[0], 26))
            choice("1", 1, args {
            
            pluralListRef("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_InWorldBorder_sl") {
        ifPlayer("InWorldBorder", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsInGameMode_t") {
        ifPlayer("IsInGameMode", args {
            singleton("0", blockTag("Game Mode", "Survival", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_UsingPack_") {
        ifPlayer("UsingPack", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsSwimming_") {
        ifPlayer("IsSwimming", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__StandingOn__v0p1") {
        ifPlayer(" StandingOn ", args {
            choice("0", 0, args {
            
            plural("0", listOf(params[0]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__StandingOn__v0p2p2") {
        ifPlayer(" StandingOn ", args {
            choice("0", 0, args {
            
            plural("0", listOf(params[0], params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__StandingOn__v0p3p3p3") {
        ifPlayer(" StandingOn ", args {
            choice("0", 0, args {
            
            plural("0", listOf(params[0], params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__StandingOn__v0pl") {
        ifPlayer(" StandingOn ", args {
            choice("0", 0, args {
            
            pluralListRef("0", params[0])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__StandingOn__v1p1") {
        ifPlayer(" StandingOn ", args {
            choice("0", 1, args {
            
            plural("0", listOf(params[0]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__StandingOn__v1p2p2") {
        ifPlayer(" StandingOn ", args {
            choice("0", 1, args {
            
            plural("0", listOf(params[0], params[1]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__StandingOn__v1p3p3p3") {
        ifPlayer(" StandingOn ", args {
            choice("0", 1, args {
            
            plural("0", listOf(params[0], params[1], params[2]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER__StandingOn__v1pl") {
        ifPlayer(" StandingOn ", args {
            choice("0", 1, args {
            
            pluralListRef("0", params[0])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsGrounded_") {
        ifPlayer("IsGrounded", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_OwnsProduct_st") {
        ifPlayer("OwnsProduct", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsHolding_tp1") {
        ifPlayer("IsHolding", args {
            singleton("0", blockTag("Hand Slot", "Either hand", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsHolding_tp2p2") {
        ifPlayer("IsHolding", args {
            singleton("0", blockTag("Hand Slot", "Either hand", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsHolding_tp3p3p3") {
        ifPlayer("IsHolding", args {
            singleton("0", blockTag("Hand Slot", "Either hand", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsHolding_tpl") {
        ifPlayer("IsHolding", args {
            singleton("0", blockTag("Hand Slot", "Either hand", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsBlocking_") {
        ifPlayer("IsBlocking", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsHitboxNear_tp1sn") {
        ifPlayer("IsHitboxNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsHitboxNear_tp2p2sn") {
        ifPlayer("IsHitboxNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsHitboxNear_tp3p3p3sn") {
        ifPlayer("IsHitboxNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_IsHitboxNear_tplsn") {
        ifPlayer("IsHitboxNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasPotion_ttp1") {
        ifPlayer("HasPotion", args {
            singleton("0", blockTag("Check Properties", "None", params[0], 25))
            singleton("1", blockTag("Check Mode", "Has any effect", params[1], 26))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasPotion_ttp2p2") {
        ifPlayer("HasPotion", args {
            singleton("0", blockTag("Check Properties", "None", params[0], 25))
            singleton("1", blockTag("Check Mode", "Has any effect", params[1], 26))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasPotion_ttp3p3p3") {
        ifPlayer("HasPotion", args {
            singleton("0", blockTag("Check Properties", "None", params[0], 25))
            singleton("1", blockTag("Check Mode", "Has any effect", params[1], 26))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_HasPotion_ttpl") {
        ifPlayer("HasPotion", args {
            singleton("0", blockTag("Check Properties", "None", params[0], 25))
            singleton("1", blockTag("Check Mode", "Has any effect", params[1], 26))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_NameEquals_p1") {
        ifPlayer("NameEquals", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_NameEquals_p2p2") {
        ifPlayer("NameEquals", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_NameEquals_p3p3p3") {
        ifPlayer("NameEquals", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_NameEquals_pl") {
        ifPlayer("NameEquals", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_PLAYER_CanFly_") {
        ifPlayer("CanFly", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FillContainer_slp1") {
        gameAction("FillContainer", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FillContainer_slp2p2") {
        gameAction("FillContainer", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FillContainer_slp3p3p3") {
        gameAction("FillContainer", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FillContainer_slpl") {
        gameAction("FillContainer", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BreakBlock_p1") {
        gameAction("BreakBlock", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BreakBlock_p2p2") {
        gameAction("BreakBlock", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BreakBlock_p3p3p3") {
        gameAction("BreakBlock", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BreakBlock_pl") {
        gameAction("BreakBlock", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_EventAirChange_sn") {
        gameAction("EventAirChange", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_EventKnockback_sv") {
        gameAction("EventKnockback", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ChangeSign_tslsnsc") {
        gameAction("ChangeSign", args {
            singleton("0", blockTag("Sign Side", "Front", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_WebRequest_ttstst") {
        gameAction("WebRequest", args {
            singleton("0", blockTag("Request Method", "Post", params[0], 25))
            singleton("1", blockTag("Content Type", "text/plain", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SimulationDistance_sn") {
        gameAction("SimulationDistance", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetEventDeathMsg_sc") {
        gameAction("SetEventDeathMsg", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_WriteTransaction_sbslslp1") {
        gameAction("WriteTransaction", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_WriteTransaction_sbslslp2p2") {
        gameAction("WriteTransaction", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_WriteTransaction_sbslslp3p3p3") {
        gameAction("WriteTransaction", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_WriteTransaction_sbslslpl") {
        gameAction("WriteTransaction", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetWorldTime_sn") {
        gameAction("SetWorldTime", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp1p1") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1]))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp1p2p2") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1]))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp1p3p3p3") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1]))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp1pl") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1]))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp2p2p1") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            plural("2", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp2p2p2p2") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            plural("2", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp2p2p3p3p3") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            plural("2", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp2p2pl") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            pluralListRef("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp3p3p3p1") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            plural("2", listOf(params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp3p3p3p2p2") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            plural("2", listOf(params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp3p3p3p3p3p3") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            plural("2", listOf(params[4], params[5], params[6]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tp3p3p3pl") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            pluralListRef("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tplp1") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            pluralListRef("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tplp2p2") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            pluralListRef("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tplp3p3p3") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            pluralListRef("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockData_tplpl") {
        gameAction("SetBlockData", args {
            singleton("0", blockTag("Overwrite Existing Data", "False", params[0], 26))
            pluralListRef("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_Firework_ttsisl") {
        gameAction("Firework", args {
            singleton("0", blockTag("Instant", "False", params[0], 25))
            singleton("1", blockTag("Movement", "Upwards", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetEventDamage_sn") {
        gameAction("SetEventDamage", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_GetDialogText_svst") {
        gameAction("GetDialogText", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_AdvanceWeather_t") {
        gameAction("AdvanceWeather", args {
            singleton("0", blockTag("Has Weather Cycle", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FireSpreadRadius_sn") {
        gameAction("FireSpreadRadius", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnItem_tscslp1") {
        gameAction("SpawnItem", args {
            singleton("0", blockTag("Apply Item Motion", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnItem_tscslp2p2") {
        gameAction("SpawnItem", args {
            singleton("0", blockTag("Apply Item Motion", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnItem_tscslp3p3p3") {
        gameAction("SpawnItem", args {
            singleton("0", blockTag("Apply Item Motion", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnItem_tscslpl") {
        gameAction("SpawnItem", args {
            singleton("0", blockTag("Apply Item Motion", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SignColor_tttsl") {
        gameAction("SignColor", args {
            singleton("0", blockTag("Sign Side", "Front", params[0], 24))
            singleton("1", blockTag("Text Color", "Black", params[1], 25))
            singleton("2", blockTag("Glowing", "Disable", params[2], 26))
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ShulkerBullet_sl") {
        gameAction("ShulkerBullet", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_MobSpawning_t") {
        gameAction("MobSpawning", args {
            singleton("0", blockTag("Mob Spawning", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetContainer_slp1") {
        gameAction("SetContainer", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetContainer_slp2p2") {
        gameAction("SetContainer", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetContainer_slp3p3p3") {
        gameAction("SetContainer", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetContainer_slpl") {
        gameAction("SetContainer", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnInteraction_tslsnsn") {
        gameAction("SpawnInteraction", args {
            singleton("0", blockTag("Responsive", "Disable", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetItemInSlot_slsisn") {
        gameAction("SetItemInSlot", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_CloneRegion_ttslslslsl") {
        gameAction("CloneRegion", args {
            singleton("0", blockTag("Ignore Air", "False", params[0], 25))
            singleton("1", blockTag("Clone Block Entities", "True", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBookSigning_t") {
        gameAction("SetBookSigning", args {
            singleton("0", blockTag("Will Sign", "False", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_UncancelEvent_") {
        gameAction("UncancelEvent", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetLecternBook_slsisn") {
        gameAction("SetLecternBook", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnArmorStand_tslscsisisisisisi") {
        gameAction("SpawnArmorStand", args {
            singleton("0", blockTag("Visibility", "Visible", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnBlockDisp_slsbp1") {
        gameAction("SpawnBlockDisp", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnBlockDisp_slsbp2p2") {
        gameAction("SpawnBlockDisp", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnBlockDisp_slsbp3p3p3") {
        gameAction("SpawnBlockDisp", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnBlockDisp_slsbpl") {
        gameAction("SpawnBlockDisp", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_RedstoneStrength_sn") {
        gameAction("RedstoneStrength", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_GetDialogNumber_svst") {
        gameAction("GetDialogNumber", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ClearContainer_sl") {
        gameAction("ClearContainer", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_TraderSpawning_t") {
        gameAction("TraderSpawning", args {
            singleton("0", blockTag("Trader Spawning", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_CancelEvent_") {
        gameAction("CancelEvent", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnFangs_slsc") {
        gameAction("SpawnFangs", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetEventSound_ss") {
        gameAction("SetEventSound", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetEventXP_sn") {
        gameAction("SetEventXP", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_LockContainer_slst") {
        gameAction("LockContainer", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetExhaustion_sn") {
        gameAction("SetExhaustion", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_AdvanceTime_t") {
        gameAction("AdvanceTime", args {
            singleton("0", blockTag("Advance Time", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ClearItems_slp1") {
        gameAction("ClearItems", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ClearItems_slp2p2") {
        gameAction("ClearItems", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ClearItems_slp3p3p3") {
        gameAction("ClearItems", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ClearItems_slpl") {
        gameAction("ClearItems", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetFurnaceSpeed_slsn") {
        gameAction("SetFurnaceSpeed", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BlockDropsOn_") {
        gameAction("BlockDropsOn", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnMannequin_ttsislsc") {
        gameAction("SpawnMannequin", args {
            singleton("0", blockTag("Movable", "True", params[0], 26))
            singleton("1", blockTag("Main Hand", "Left Hand", params[1], 25))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ViewDistance_sn") {
        gameAction("ViewDistance", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BoneMeal_tp1sn") {
        gameAction("BoneMeal", args {
            singleton("0", blockTag("Show Particles", "True", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BoneMeal_tp2p2sn") {
        gameAction("BoneMeal", args {
            singleton("0", blockTag("Show Particles", "True", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BoneMeal_tp3p3p3sn") {
        gameAction("BoneMeal", args {
            singleton("0", blockTag("Show Particles", "True", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BoneMeal_tplsn") {
        gameAction("BoneMeal", args {
            singleton("0", blockTag("Show Particles", "True", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetDifficulty_t") {
        gameAction("SetDifficulty", args {
            singleton("0", blockTag("Difficulty", "Peaceful", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_DebugStackTrace_") {
        gameAction("DebugStackTrace", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FallingBlock_ttv0slsbp1") {
        gameAction("FallingBlock", args {
            singleton("0", blockTag("Hurt Hit Entities", "False", params[0], 26))
            singleton("1", blockTag("Reform on Impact", "True", params[1], 25))
            choice("2", 0, args {
            
            singleton("0", params[2])
            singleton("1", params[3])
            plural("2", listOf(params[4]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FallingBlock_ttv0slsbp2p2") {
        gameAction("FallingBlock", args {
            singleton("0", blockTag("Hurt Hit Entities", "False", params[0], 26))
            singleton("1", blockTag("Reform on Impact", "True", params[1], 25))
            choice("2", 0, args {
            
            singleton("0", params[2])
            singleton("1", params[3])
            plural("2", listOf(params[4], params[5]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FallingBlock_ttv0slsbp3p3p3") {
        gameAction("FallingBlock", args {
            singleton("0", blockTag("Hurt Hit Entities", "False", params[0], 26))
            singleton("1", blockTag("Reform on Impact", "True", params[1], 25))
            choice("2", 0, args {
            
            singleton("0", params[2])
            singleton("1", params[3])
            plural("2", listOf(params[4], params[5], params[6]))
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FallingBlock_ttv0slsbpl") {
        gameAction("FallingBlock", args {
            singleton("0", blockTag("Hurt Hit Entities", "False", params[0], 26))
            singleton("1", blockTag("Reform on Impact", "True", params[1], 25))
            choice("2", 0, args {
            
            singleton("0", params[2])
            singleton("1", params[3])
            pluralListRef("2", params[4])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_FallingBlock_ttv1sl") {
        gameAction("FallingBlock", args {
            singleton("0", blockTag("Hurt Hit Entities", "False", params[0], 26))
            singleton("1", blockTag("Reform on Impact", "True", params[1], 25))
            choice("2", 1, args {
            
            singleton("0", params[2])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetDisplayedItem_si") {
        gameAction("SetDisplayedItem", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_DiscordWebhook_stst") {
        gameAction("DiscordWebhook", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_TickBlock_p1sn") {
        gameAction("TickBlock", args {
            plural("0", listOf(params[0]))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_TickBlock_p2p2sn") {
        gameAction("TickBlock", args {
            plural("0", listOf(params[0], params[1]))
            singleton("1", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_TickBlock_p3p3p3sn") {
        gameAction("TickBlock", args {
            plural("0", listOf(params[0], params[1], params[2]))
            singleton("1", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_TickBlock_plsn") {
        gameAction("TickBlock", args {
            pluralListRef("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ReplaceItems_slp1sn") {
        gameAction("ReplaceItems", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ReplaceItems_slp2p2sn") {
        gameAction("ReplaceItems", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ReplaceItems_slp3p3p3sn") {
        gameAction("ReplaceItems", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ReplaceItems_slplsn") {
        gameAction("ReplaceItems", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_PruneChunks_") {
        gameAction("PruneChunks", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetEventProj_sp") {
        gameAction("SetEventProj", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_RandomTickSpeed_sn") {
        gameAction("RandomTickSpeed", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_Explosion_slsn") {
        gameAction("Explosion", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnMob_ssslsnscp1sisisisisisi") {
        gameAction("SpawnMob", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            plural("4", listOf(params[4]))
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
            singleton("9", params[9])
            singleton("10", params[10])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnMob_ssslsnscp2p2sisisisisisi") {
        gameAction("SpawnMob", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            plural("4", listOf(params[4], params[5]))
            singleton("5", params[6])
            singleton("6", params[7])
            singleton("7", params[8])
            singleton("8", params[9])
            singleton("9", params[10])
            singleton("10", params[11])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnMob_ssslsnscp3p3p3sisisisisisi") {
        gameAction("SpawnMob", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            plural("4", listOf(params[4], params[5], params[6]))
            singleton("5", params[7])
            singleton("6", params[8])
            singleton("7", params[9])
            singleton("8", params[10])
            singleton("9", params[11])
            singleton("10", params[12])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnMob_ssslsnscplsisisisisisi") {
        gameAction("SpawnMob", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            pluralListRef("4", params[4])
            singleton("5", params[5])
            singleton("6", params[6])
            singleton("7", params[7])
            singleton("8", params[8])
            singleton("9", params[9])
            singleton("10", params[10])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBrushableItem_slsi") {
        gameAction("SetBrushableItem", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnEnderEye_tslslsnsc") {
        gameAction("SpawnEnderEye", args {
            singleton("0", blockTag("End of Lifespan", "Random", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnPotionCloud_slp1scsnsn") {
        gameAction("SpawnPotionCloud", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnPotionCloud_slp2p2scsnsn") {
        gameAction("SpawnPotionCloud", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
            singleton("3", params[4])
            singleton("4", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnPotionCloud_slp3p3p3scsnsn") {
        gameAction("SpawnPotionCloud", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
            singleton("3", params[5])
            singleton("4", params[6])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnPotionCloud_slplscsnsn") {
        gameAction("SpawnPotionCloud", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_LaunchProj_spslscsnsn") {
        gameAction("LaunchProj", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp1p1") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp1p2p2") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp1p3p3p3") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp1pl") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp2p2p1") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            plural("2", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp2p2p2p2") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            plural("2", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp2p2p3p3p3") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            plural("2", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp2p2pl") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            pluralListRef("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp3p3p3p1") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            plural("2", listOf(params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp3p3p3p2p2") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            plural("2", listOf(params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp3p3p3p3p3p3") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            plural("2", listOf(params[4], params[5], params[6]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbp3p3p3pl") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            pluralListRef("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbplp1") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbplp2p2") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbplp3p3p3") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION__SetBlock__sbplpl") {
        gameAction(" SetBlock ", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnItemDisp_slsi") {
        gameAction("SpawnItemDisp", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBlockGrowth_tslsn") {
        gameAction("SetBlockGrowth", args {
            singleton("0", blockTag("Growth Unit", "Growth Stage Number", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetContainerName_slsc") {
        gameAction("SetContainerName", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetHead_slv0si") {
        gameAction("SetHead", args {
            singleton("0", params[0])
            choice("1", 0, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetHead_slv1st") {
        gameAction("SetHead", args {
            singleton("0", params[0])
            choice("1", 1, args {
            
            singleton("0", params[1])
            })
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_RemoveItems_slp1") {
        gameAction("RemoveItems", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_RemoveItems_slp2p2") {
        gameAction("RemoveItems", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_RemoveItems_slp3p3p3") {
        gameAction("RemoveItems", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_RemoveItems_slpl") {
        gameAction("RemoveItems", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetRegion_sbslslp1") {
        gameAction("SetRegion", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetRegion_sbslslp2p2") {
        gameAction("SetRegion", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetRegion_sbslslp3p3p3") {
        gameAction("SetRegion", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetRegion_sbslslpl") {
        gameAction("SetRegion", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SleepPercentage_sn") {
        gameAction("SleepPercentage", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_VineSpreading_t") {
        gameAction("VineSpreading", args {
            singleton("0", blockTag("Vine Spreading", "Enable", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnTNT_slsnsnsc") {
        gameAction("SpawnTNT", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnExpOrb_slsnsc") {
        gameAction("SpawnExpOrb", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetBiome_slslst") {
        gameAction("SetBiome", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetEventHeal_sn") {
        gameAction("SetEventHeal", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_ApplyTransaction_") {
        gameAction("ApplyTransaction", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_GenerateTree_tsl") {
        gameAction("GenerateTree", args {
            singleton("0", blockTag("Tree Type", "Oak Tree", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnCrystal_tslsc") {
        gameAction("SpawnCrystal", args {
            singleton("0", blockTag("Show Bottom", "True", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SetCampfireItem_tslsisn") {
        gameAction("SetCampfireItem", args {
            singleton("0", blockTag("Campfire Slot", "1", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnTextDisplay_ttslp1") {
        gameAction("SpawnTextDisplay", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnTextDisplay_ttslp2p2") {
        gameAction("SpawnTextDisplay", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnTextDisplay_ttslp3p3p3") {
        gameAction("SpawnTextDisplay", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnTextDisplay_ttslpl") {
        gameAction("SpawnTextDisplay", args {
            singleton("0", blockTag("Text Value Merging", "No spaces", params[0], 26))
            singleton("1", blockTag("Inherit Styles", "True", params[1], 25))
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_SpawnVehicle_svslsc") {
        gameAction("SpawnVehicle", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_Lightning_sl") {
        gameAction("Lightning", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.GAME_ACTION_BlockDropsOff_") {
        gameAction("BlockDropsOff", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_IsSigningBook_") {
        ifGame("IsSigningBook", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasEntitiesName_tp1") {
        ifGame("HasEntitiesName", args {
            singleton("0", blockTag("Check Mode", "Has All Entities", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasEntitiesName_tp2p2") {
        ifGame("HasEntitiesName", args {
            singleton("0", blockTag("Check Mode", "Has All Entities", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasEntitiesName_tp3p3p3") {
        ifGame("HasEntitiesName", args {
            singleton("0", blockTag("Check Mode", "Has All Entities", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasEntitiesName_tpl") {
        ifGame("HasEntitiesName", args {
            singleton("0", blockTag("Check Mode", "Has All Entities", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasRoomForItem_tslp1") {
        ifGame("HasRoomForItem", args {
            singleton("0", blockTag("Check Mode", "Has Room for Any Item", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasRoomForItem_tslp2p2") {
        ifGame("HasRoomForItem", args {
            singleton("0", blockTag("Check Mode", "Has Room for Any Item", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasRoomForItem_tslp3p3p3") {
        ifGame("HasRoomForItem", args {
            singleton("0", blockTag("Check Mode", "Has Room for Any Item", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasRoomForItem_tslpl") {
        ifGame("HasRoomForItem", args {
            singleton("0", blockTag("Check Mode", "Has Room for Any Item", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventBlockEquals_p1") {
        ifGame("EventBlockEquals", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventBlockEquals_p2p2") {
        ifGame("EventBlockEquals", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventBlockEquals_p3p3p3") {
        ifGame("EventBlockEquals", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventBlockEquals_pl") {
        ifGame("EventBlockEquals", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_CommandEquals_ttp1") {
        ifGame("CommandEquals", args {
            singleton("0", blockTag("Check Mode", "Check entire command", params[0], 26))
            singleton("1", blockTag("Ignore Case", "True", params[1], 25))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_CommandEquals_ttp2p2") {
        ifGame("CommandEquals", args {
            singleton("0", blockTag("Check Mode", "Check entire command", params[0], 26))
            singleton("1", blockTag("Ignore Case", "True", params[1], 25))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_CommandEquals_ttp3p3p3") {
        ifGame("CommandEquals", args {
            singleton("0", blockTag("Check Mode", "Check entire command", params[0], 26))
            singleton("1", blockTag("Ignore Case", "True", params[1], 25))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_CommandEquals_ttpl") {
        ifGame("CommandEquals", args {
            singleton("0", blockTag("Check Mode", "Check entire command", params[0], 26))
            singleton("1", blockTag("Ignore Case", "True", params[1], 25))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventItemEquals_tp1") {
        ifGame("EventItemEquals", args {
            singleton("0", blockTag("Comparison Mode", "Ignore stack size/durability", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventItemEquals_tp2p2") {
        ifGame("EventItemEquals", args {
            singleton("0", blockTag("Comparison Mode", "Ignore stack size/durability", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventItemEquals_tp3p3p3") {
        ifGame("EventItemEquals", args {
            singleton("0", blockTag("Comparison Mode", "Ignore stack size/durability", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventItemEquals_tpl") {
        ifGame("EventItemEquals", args {
            singleton("0", blockTag("Comparison Mode", "Ignore stack size/durability", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME__SignHasTxt__tttslp1") {
        ifGame(" SignHasTxt ", args {
            singleton("0", blockTag("Sign Line", "All lines", params[0], 26))
            singleton("1", blockTag("Sign Side", "Front", params[1], 25))
            singleton("2", blockTag("Check Mode", "Contains", params[2], 24))
            singleton("3", params[3])
            plural("4", listOf(params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME__SignHasTxt__tttslp2p2") {
        ifGame(" SignHasTxt ", args {
            singleton("0", blockTag("Sign Line", "All lines", params[0], 26))
            singleton("1", blockTag("Sign Side", "Front", params[1], 25))
            singleton("2", blockTag("Check Mode", "Contains", params[2], 24))
            singleton("3", params[3])
            plural("4", listOf(params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME__SignHasTxt__tttslp3p3p3") {
        ifGame(" SignHasTxt ", args {
            singleton("0", blockTag("Sign Line", "All lines", params[0], 26))
            singleton("1", blockTag("Sign Side", "Front", params[1], 25))
            singleton("2", blockTag("Check Mode", "Contains", params[2], 24))
            singleton("3", params[3])
            plural("4", listOf(params[4], params[5], params[6]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME__SignHasTxt__tttslpl") {
        ifGame(" SignHasTxt ", args {
            singleton("0", blockTag("Sign Line", "All lines", params[0], 26))
            singleton("1", blockTag("Sign Side", "Front", params[1], 25))
            singleton("2", blockTag("Check Mode", "Contains", params[2], 24))
            singleton("3", params[3])
            pluralListRef("4", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_AttackIsCrit_") {
        ifGame("AttackIsCrit", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_ContainerHas_slp1") {
        ifGame("ContainerHas", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_ContainerHas_slp2p2") {
        ifGame("ContainerHas", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_ContainerHas_slp3p3p3") {
        ifGame("ContainerHas", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_ContainerHas_slpl") {
        ifGame("ContainerHas", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_DialogInputTrue_st") {
        ifGame("DialogInputTrue", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasEntitiesUUID_tp1") {
        ifGame("HasEntitiesUUID", args {
            singleton("0", blockTag("Check Mode", "Has All Entities", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasEntitiesUUID_tp2p2") {
        ifGame("HasEntitiesUUID", args {
            singleton("0", blockTag("Check Mode", "Has All Entities", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasEntitiesUUID_tp3p3p3") {
        ifGame("HasEntitiesUUID", args {
            singleton("0", blockTag("Check Mode", "Has All Entities", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasEntitiesUUID_tpl") {
        ifGame("HasEntitiesUUID", args {
            singleton("0", blockTag("Check Mode", "Has All Entities", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventChunkNew_") {
        ifGame("EventChunkNew", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp1p1") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp1p2p2") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp1p3p3p3") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp1pl") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp2p2p1") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            plural("2", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp2p2p2p2") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            plural("2", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp2p2p3p3p3") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            plural("2", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp2p2pl") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
            pluralListRef("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp3p3p3p1") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            plural("2", listOf(params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp3p3p3p2p2") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            plural("2", listOf(params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp3p3p3p3p3p3") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            plural("2", listOf(params[4], params[5], params[6]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slp3p3p3pl") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
            pluralListRef("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slplp1") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slplp2p2") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slplp3p3p3") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockEquals_slplpl") {
        ifGame("BlockEquals", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_InBlock_sl") {
        ifGame("InBlock", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_MovementKey_tt") {
        ifGame("MovementKey", args {
            singleton("0", blockTag("Movement Key", "Forward (W)", params[0], 25))
            singleton("1", blockTag("Action", "Just pressed", params[1], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockPowered_tp1") {
        ifGame("BlockPowered", args {
            singleton("0", blockTag("Redstone Power Mode", "Direct power", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockPowered_tp2p2") {
        ifGame("BlockPowered", args {
            singleton("0", blockTag("Redstone Power Mode", "Direct power", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockPowered_tp3p3p3") {
        ifGame("BlockPowered", args {
            singleton("0", blockTag("Redstone Power Mode", "Direct power", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_BlockPowered_tpl") {
        ifGame("BlockPowered", args {
            singleton("0", blockTag("Redstone Power Mode", "Direct power", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasPlayer_p1") {
        ifGame("HasPlayer", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasPlayer_p2p2") {
        ifGame("HasPlayer", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasPlayer_p3p3p3") {
        ifGame("HasPlayer", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_HasPlayer_pl") {
        ifGame("HasPlayer", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_ContainerHasAll_slp1") {
        ifGame("ContainerHasAll", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_ContainerHasAll_slp2p2") {
        ifGame("ContainerHasAll", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_ContainerHasAll_slp3p3p3") {
        ifGame("ContainerHasAll", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_ContainerHasAll_slpl") {
        ifGame("ContainerHasAll", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_CmdArgEquals_tp1sn") {
        ifGame("CmdArgEquals", args {
            singleton("0", blockTag("Ignore Case", "True", params[0], 26))
            plural("1", listOf(params[1]))
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_CmdArgEquals_tp2p2sn") {
        ifGame("CmdArgEquals", args {
            singleton("0", blockTag("Ignore Case", "True", params[0], 26))
            plural("1", listOf(params[1], params[2]))
            singleton("2", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_CmdArgEquals_tp3p3p3sn") {
        ifGame("CmdArgEquals", args {
            singleton("0", blockTag("Ignore Case", "True", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
            singleton("2", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_CmdArgEquals_tplsn") {
        ifGame("CmdArgEquals", args {
            singleton("0", blockTag("Ignore Case", "True", params[0], 26))
            pluralListRef("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_EventCancelled_") {
        ifGame("EventCancelled", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_GAME_IsChunkLoaded_sl") {
        ifGame("IsChunkLoaded", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_leeq_snsn") {
        ifVar("<=", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ItemHasEnchant_sistsn") {
        ifVar("ItemHasEnchant", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ItemIsBlock_si") {
        ifVar("ItemIsBlock", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictValueEquals_sdstp1") {
        ifVar("DictValueEquals", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictValueEquals_sdstp2p2") {
        ifVar("DictValueEquals", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictValueEquals_sdstp3p3p3") {
        ifVar("DictValueEquals", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictValueEquals_sdstpl") {
        ifVar("DictValueEquals", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ItemHasTag_sistsn") {
        ifVar("ItemHasTag", args {
            singleton("0", params[0])
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ListSizeEquals_slsn") {
        ifVar("ListSizeEquals", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_StringMatches_ttstp1") {
        ifVar("StringMatches", args {
            singleton("0", blockTag("Regular Expressions", "Disable", params[0], 26))
            singleton("1", blockTag("Ignore Case", "False", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_StringMatches_ttstp2p2") {
        ifVar("StringMatches", args {
            singleton("0", blockTag("Regular Expressions", "Disable", params[0], 26))
            singleton("1", blockTag("Ignore Case", "False", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_StringMatches_ttstp3p3p3") {
        ifVar("StringMatches", args {
            singleton("0", blockTag("Regular Expressions", "Disable", params[0], 26))
            singleton("1", blockTag("Ignore Case", "False", params[1], 25))
            singleton("2", params[2])
            plural("3", listOf(params[3], params[4], params[5]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_StringMatches_ttstpl") {
        ifVar("StringMatches", args {
            singleton("0", blockTag("Regular Expressions", "Disable", params[0], 26))
            singleton("1", blockTag("Ignore Case", "False", params[1], 25))
            singleton("2", params[2])
            pluralListRef("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_IsFiltered_tttttst") {
        ifVar("IsFiltered", args {
            singleton("0", blockTag("Link Filter", "True", params[0], 26))
            singleton("1", blockTag("Swear Filter", "True", params[1], 25))
            singleton("2", blockTag("Caps Filter", "True", params[2], 24))
            singleton("3", blockTag("Character Spacing Filter", "True", params[3], 23))
            singleton("4", blockTag("Character Drag Filter", "True", params[4], 22))
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_StartsWith_tstp1") {
        ifVar("StartsWith", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_StartsWith_tstp2p2") {
        ifVar("StartsWith", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_StartsWith_tstp3p3p3") {
        ifVar("StartsWith", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_StartsWith_tstpl") {
        ifVar("StartsWith", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ListValueEq_slsnp1") {
        ifVar("ListValueEq", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ListValueEq_slsnp2p2") {
        ifVar("ListValueEq", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ListValueEq_slsnp3p3p3") {
        ifVar("ListValueEq", args {
            singleton("0", params[0])
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ListValueEq_slsnpl") {
        ifVar("ListValueEq", args {
            singleton("0", params[0])
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_VarIsType_tsa") {
        ifVar("VarIsType", args {
            singleton("0", blockTag("Variable Type", "Number", params[0], 26))
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE__InRange__tsasasa") {
        ifVar(" InRange ", args {
            singleton("0", blockTag("Location Handling", "Exact", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ValueIsEmpty_st") {
        ifVar("ValueIsEmpty", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_VarExists_sv") {
        ifVar("VarExists", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictHasKeys_tsdp1") {
        ifVar("DictHasKeys", args {
            singleton("0", blockTag("Check Mode", "Has Any Key", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictHasKeys_tsdp2p2") {
        ifVar("DictHasKeys", args {
            singleton("0", blockTag("Check Mode", "Has Any Key", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictHasKeys_tsdp3p3p3") {
        ifVar("DictHasKeys", args {
            singleton("0", blockTag("Check Mode", "Has Any Key", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictHasKeys_tsdpl") {
        ifVar("DictHasKeys", args {
            singleton("0", blockTag("Check Mode", "Has Any Key", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_BlockIsSolid_sb") {
        ifVar("BlockIsSolid", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ItemEquals_tsip1") {
        ifVar("ItemEquals", args {
            singleton("0", blockTag("Comparison Mode", "Exactly equals", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ItemEquals_tsip2p2") {
        ifVar("ItemEquals", args {
            singleton("0", blockTag("Comparison Mode", "Exactly equals", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ItemEquals_tsip3p3p3") {
        ifVar("ItemEquals", args {
            singleton("0", blockTag("Comparison Mode", "Exactly equals", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ItemEquals_tsipl") {
        ifVar("ItemEquals", args {
            singleton("0", blockTag("Comparison Mode", "Exactly equals", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ListContains_tslp1") {
        ifVar("ListContains", args {
            singleton("0", blockTag("Check Mode", "Has Any Value", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ListContains_tslp2p2") {
        ifVar("ListContains", args {
            singleton("0", blockTag("Check Mode", "Has Any Value", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ListContains_tslp3p3p3") {
        ifVar("ListContains", args {
            singleton("0", blockTag("Check Mode", "Has Any Value", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ListContains_tslpl") {
        ifVar("ListContains", args {
            singleton("0", blockTag("Check Mode", "Has Any Value", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_IsTooltipVisible_si") {
        ifVar("IsTooltipVisible", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_LocIsNear_tslp1sn") {
        ifVar("LocIsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_LocIsNear_tslp2p2sn") {
        ifVar("LocIsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
            singleton("3", params[4])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_LocIsNear_tslp3p3p3sn") {
        ifVar("LocIsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
            singleton("3", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_LocIsNear_tslplsn") {
        ifVar("LocIsNear", args {
            singleton("0", blockTag("Shape", "Sphere", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ItemIsUnbreakable_si") {
        ifVar("ItemIsUnbreakable", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_Contains_tstp1") {
        ifVar("Contains", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_Contains_tstp2p2") {
        ifVar("Contains", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_Contains_tstp3p3p3") {
        ifVar("Contains", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_Contains_tstpl") {
        ifVar("Contains", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_noteq_sap1") {
        ifVar("!=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_noteq_sap2p2") {
        ifVar("!=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_noteq_sap3p3p3") {
        ifVar("!=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_noteq_sapl") {
        ifVar("!=", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_le_snsn") {
        ifVar("<", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_eq_sap1") {
        ifVar("=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_eq_sap2p2") {
        ifVar("=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_eq_sap3p3p3") {
        ifVar("=", args {
            singleton("0", params[0])
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_eq_sapl") {
        ifVar("=", args {
            singleton("0", params[0])
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_ge_snsn") {
        ifVar(">", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_EndsWith_tstp1") {
        ifVar("EndsWith", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_EndsWith_tstp2p2") {
        ifVar("EndsWith", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_EndsWith_tstp3p3p3") {
        ifVar("EndsWith", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            plural("2", listOf(params[2], params[3], params[4]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_EndsWith_tstpl") {
        ifVar("EndsWith", args {
            singleton("0", blockTag("Ignore Case", "False", params[0], 26))
            singleton("1", params[1])
            pluralListRef("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_geeq_snsn") {
        ifVar(">=", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.IF_VARIABLE_DictHasKey_sdst") {
        ifVar("DictHasKey", args {
            singleton("0", params[0])
            singleton("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_LastMob_") {
        selectObject("LastMob", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_RandomPlayer_sn") {
        selectObject("RandomPlayer", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_LastEntity_") {
        selectObject("LastEntity", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityName_tp1") {
        selectObject("EntityName", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            plural("1", listOf(params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityName_tp2p2") {
        selectObject("EntityName", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            plural("1", listOf(params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityName_tp3p3p3") {
        selectObject("EntityName", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            plural("1", listOf(params[1], params[2], params[3]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityName_tpl") {
        selectObject("EntityName", args {
            singleton("0", blockTag("Ignore Formatting", "True", params[0], 26))
            pluralListRef("1", params[1])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_FilterRandom_sn") {
        selectObject("FilterRandom", args {
            singleton("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityUUID_p1") {
        selectObject("EntityUUID", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityUUID_p2p2") {
        selectObject("EntityUUID", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityUUID_p3p3p3") {
        selectObject("EntityUUID", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntityUUID_pl") {
        selectObject("EntityUUID", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_PlayerName_p1") {
        selectObject("PlayerName", args {
            plural("0", listOf(params[0]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_PlayerName_p2p2") {
        selectObject("PlayerName", args {
            plural("0", listOf(params[0], params[1]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_PlayerName_p3p3p3") {
        selectObject("PlayerName", args {
            plural("0", listOf(params[0], params[1], params[2]))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_PlayerName_pl") {
        selectObject("PlayerName", args {
            pluralListRef("0", params[0])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_AllEntities_") {
        selectObject("AllEntities", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_FilterDistance_ttslsn") {
        selectObject("FilterDistance", args {
            singleton("0", blockTag("Ignore Y-Axis", "False", params[0], 25))
            singleton("1", blockTag("Compare Mode", "Nearest", params[1], 26))
            singleton("2", params[2])
            singleton("3", params[3])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_FilterRay_tsvslsnsnsn") {
        selectObject("FilterRay", args {
            singleton("0", blockTag("Block Collision", "Solid blocks", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
            singleton("3", params[3])
            singleton("4", params[4])
            singleton("5", params[5])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Reset_") {
        selectObject("Reset", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EventTarget_t") {
        selectObject("EventTarget", args {
            singleton("0", blockTag("Event Target", "Default", params[0], 26))
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_EntitiesCond_") {
        selectObject("EntitiesCond", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_AllPlayers_") {
        selectObject("AllPlayers", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_Invert_") {
        selectObject("Invert", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_FilterCondition_") {
        selectObject("FilterCondition", args {
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_FilterSort_tsasn") {
        selectObject("FilterSort", args {
            singleton("0", blockTag("Sort Order", "Ascending", params[0], 26))
            singleton("1", params[1])
            singleton("2", params[2])
        })
    }

    register("diamondfire.intrinsics.codeblocks.SELECT_OBJECT_PlayersCond_") {
        selectObject("PlayersCond", args {
        })
    }
}
