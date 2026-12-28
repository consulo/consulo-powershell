// SPDX-FileCopyrightText: 2017 Andrey Dernov <https://github.com/ant-druha/>
// SPDX-FileCopyrightText: 2023 intellij-powershell contributors
// <https://github.com/intellij-powershell/intellij-powershell>
//
// SPDX-License-Identifier: Apache-2.0

package com.intellij.plugin.powershell.ide.editor.formatting;

import com.intellij.plugin.powershell.localize.PowerShellLocalize;
import consulo.language.codeStyle.WrapType;
import consulo.language.codeStyle.localize.CodeStyleLocalize;
import consulo.language.codeStyle.property.CodeStyleChoices;
import consulo.language.codeStyle.property.CodeStyleProperty;
import consulo.language.codeStyle.property.CodeStylePropertyGroup;

/**
 * The options of the code style only PowerShell has.
 */
public final class PowerShellCodeStyle {
    public static final CodeStylePropertyGroup GROUP = CodeStylePropertyGroup.create("PowerShellCodeStyleSettings");

    // spaces

    public static final CodeStyleProperty<Boolean> SPACE_BEFORE_DATA_LBRACE = GROUP.bool("SPACE_BEFORE_DATA_LBRACE")
        .title(PowerShellLocalize.uiDataLeftBrace())
        .section(CodeStyleLocalize.groupSpacesBeforeLeftBrace())
        .defaultValue(true)
        .externalName("space_before_data_left_brace")
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_BEFORE_TRAP_LBRACE = GROUP.bool("SPACE_BEFORE_TRAP_LBRACE")
        .title(PowerShellLocalize.uiTrapLeftBrace())
        .section(CodeStyleLocalize.groupSpacesBeforeLeftBrace())
        .defaultValue(true)
        .externalName("space_before_trap_left_brace")
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_WITHIN_SUB_EXPRESSION_PARENTHESES =
        GROUP.bool("SPACE_WITHIN_SUB_EXPRESSION_PARENTHESES")
            .title(PowerShellLocalize.uiSubExpressionParentheses())
            .section(CodeStyleLocalize.groupSpacesWithin())
            .defaultValue(true)
            .build();

    /**
     * Not the colon of the standard option of this name, which is the one of a ternary operator.
     */
    public static final CodeStyleProperty<Boolean> SPACE_BEFORE_COLON = GROUP.bool("SPACE_BEFORE_COLON")
        .title(PowerShellLocalize.uiBeforeColon())
        .section(CodeStyleLocalize.groupSpacesOther())
        .build();

    public static final CodeStyleProperty<Boolean> SPACE_AFTER_COLON = GROUP.bool("SPACE_AFTER_COLON")
        .title(PowerShellLocalize.uiAfterColon())
        .section(CodeStyleLocalize.groupSpacesOther())
        .defaultValue(true)
        .build();

    // wrapping and braces

    public static final CodeStyleProperty<Boolean> KEEP_SIMPLE_HASH_LITERAL_IN_ONE_LINE = GROUP.bool("KEEP_SIMPLE_HASH_LITERAL_IN_ONE_LINE")
        .title(PowerShellLocalize.uiSimpleHashLiteralsInOneLine())
        .section(CodeStyleLocalize.wrappingKeepWhenReformatting())
        .defaultValue(true)
        .build();

    public static final CodeStyleProperty<WrapType> BLOCK_PARAMETER_CLAUSE_WRAP =
        GROUP.choice("BLOCK_PARAMETER_CLAUSE_WRAP", CodeStyleChoices.WRAP)
            .title(PowerShellLocalize.uiBlockParameters())
            .section(PowerShellLocalize.uiBlockParameters())
            .build();

    public static final CodeStyleProperty<Boolean> ALIGN_MULTILINE_BLOCK_PARAMETERS = GROUP.bool("ALIGN_MULTILINE_BLOCK_PARAMETERS")
        .title(CodeStyleLocalize.wrappingAlignWhenMultiline())
        .section(PowerShellLocalize.uiBlockParameters())
        .build();

    public static final CodeStyleProperty<Boolean> BLOCK_PARAMETERS_LPAREN_ON_NEXT_LINE = GROUP.bool("BLOCK_PARAMETERS_LPAREN_ON_NEXT_LINE")
        .title(CodeStyleLocalize.wrappingNewLineAfterLpar())
        .section(PowerShellLocalize.uiBlockParameters())
        .externalName("block_parameters_new_line_after_left_paren")
        .build();

    public static final CodeStyleProperty<Boolean> BLOCK_PARAMETERS_RPAREN_ON_NEXT_LINE = GROUP.bool("BLOCK_PARAMETERS_RPAREN_ON_NEXT_LINE")
        .title(CodeStyleLocalize.wrappingRparOnNewLine())
        .section(PowerShellLocalize.uiBlockParameters())
        .defaultValue(true)
        .externalName("block_parameters_right_paren_on_new_line")
        .build();

    public static final CodeStyleProperty<WrapType> PIPELINE_TAIL_WRAP = GROUP.choice("PIPELINE_TAIL_WRAP", CodeStyleChoices.WRAP)
        .title(PowerShellLocalize.uiPipeline())
        .section(PowerShellLocalize.uiPipeline())
        .build();

    public static final CodeStyleProperty<Boolean> ALIGN_MULTILINE_PIPELINE_STATEMENT = GROUP.bool("ALIGN_MULTILINE_PIPELINE_STATEMENT")
        .title(CodeStyleLocalize.wrappingAlignWhenMultiline())
        .section(PowerShellLocalize.uiPipeline())
        .build();

    public static final CodeStyleProperty<WrapType> CATCH_TYPE_LIST_WRAP = GROUP.choice("CATCH_TYPE_LIST_WRAP", CodeStyleChoices.WRAP)
        .title(PowerShellLocalize.uiCatchTypeList())
        .section(PowerShellLocalize.uiCatchTypeList())
        .build();

    public static final CodeStyleProperty<Boolean> ALIGN_MULTILINE_CATCH_TYPE_LIST = GROUP.bool("ALIGN_MULTILINE_CATCH_TYPE_LIST")
        .title(CodeStyleLocalize.wrappingAlignWhenMultiline())
        .section(PowerShellLocalize.uiCatchTypeList())
        .build();

    public static final CodeStyleProperty<WrapType> ATTRIBUTE_ARGUMENT_WRAP = GROUP.choice("ATTRIBUTE_ARGUMENT_WRAP", CodeStyleChoices.WRAP)
        .title(PowerShellLocalize.uiAttributeArguments())
        .section(PowerShellLocalize.uiAttributeArguments())
        .build();

    public static final CodeStyleProperty<Boolean> ALIGN_MULTILINE_ATTRIBUTE_ARGUMENT = GROUP.bool("ALIGN_MULTILINE_ATTRIBUTE_ARGUMENT")
        .title(CodeStyleLocalize.wrappingAlignWhenMultiline())
        .section(PowerShellLocalize.uiAttributeArguments())
        .build();

    private PowerShellCodeStyle() {
    }
}
