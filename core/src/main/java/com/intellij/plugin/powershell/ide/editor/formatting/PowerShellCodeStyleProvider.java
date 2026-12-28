// SPDX-FileCopyrightText: 2017-2018 Andrey Dernov <https://github.com/ant-druha/>
// SPDX-FileCopyrightText: 2023-2026 intellij-powershell contributors
// <https://github.com/intellij-powershell/intellij-powershell>
//
// SPDX-License-Identifier: Apache-2.0

package com.intellij.plugin.powershell.ide.editor.formatting;

import com.intellij.plugin.powershell.PowerShellFileType;
import com.intellij.plugin.powershell.lang.PowerShellLanguage;
import com.intellij.plugin.powershell.localize.PowerShellLocalize;
import consulo.annotation.component.ExtensionImpl;
import consulo.language.Language;
import consulo.language.codeStyle.BraceStyle;
import consulo.language.codeStyle.WrapType;
import consulo.language.codeStyle.property.CodeStyleDescription;
import consulo.language.codeStyle.property.CodeStylePage;
import consulo.language.codeStyle.property.LanguageCodeStyleProvider;
import consulo.language.codeStyle.property.StandardCodeStyle;
import consulo.language.codeStyle.property.StandardCodeStylePages;
import consulo.language.codeStyle.property.StandardIndents;

/**
 * Only the standard options {@link PowerShellSpacingProcessor}, the blocks or the formatter of the platform read are on the pages.
 */
@ExtensionImpl
public final class PowerShellCodeStyleProvider implements LanguageCodeStyleProvider {
    @Override
    public Language getLanguage() {
        return PowerShellLanguage.INSTANCE;
    }

    @Override
    public void describe(CodeStyleDescription description) {
        description.group(PowerShellCodeStyle.GROUP);
        description.defaults()
            .set(StandardCodeStyle.LINE_COMMENT_AT_FIRST_COLUMN, false)
            .set(StandardCodeStyle.KEEP_SIMPLE_LAMBDAS_IN_ONE_LINE, true)
            .set(StandardCodeStyle.RIGHT_MARGIN, 115)
            .set(StandardCodeStyle.SPACE_WITHIN_BRACES, true)
            .set(StandardCodeStyle.SPACE_AFTER_TYPE_CAST, false)
            .set(StandardCodeStyle.CATCH_ON_NEW_LINE, true)
            .set(StandardCodeStyle.FINALLY_ON_NEW_LINE, true)
            .set(StandardCodeStyle.ELSE_ON_NEW_LINE, true)
            .set(StandardCodeStyle.BRACE_STYLE, BraceStyle.NextLine)
            .set(StandardCodeStyle.CLASS_BRACE_STYLE, BraceStyle.NextLine)
            .set(StandardCodeStyle.METHOD_BRACE_STYLE, BraceStyle.NextLine)
            .set(StandardCodeStyle.FIELD_ANNOTATION_WRAP, WrapType.NONE);

        description.indents(StandardIndents.SMART);
        describeSpaces(description);
        describeWrapping(description);
        description.page(StandardCodeStylePages.BLANK_LINES)
            .add(StandardCodeStyle.KEEP_BLANK_LINES_IN_CODE);

        for (CodeStylePage page : description.getPages()) {
            page.sample(PowerShellLocalize.codestyleSample(), PowerShellFileType.INSTANCE);
        }
    }

    private static void describeSpaces(CodeStyleDescription description) {
        description.page(StandardCodeStylePages.SPACES)
            .add(
                StandardCodeStyle.SPACE_BEFORE_METHOD_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_METHOD_CALL_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_IF_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_FOR_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_WHILE_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_SWITCH_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_ANOTATION_PARAMETER_LIST,
                StandardCodeStyle.SPACE_AROUND_ASSIGNMENT_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_LOGICAL_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_RELATIONAL_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_BITWISE_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_ADDITIVE_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_MULTIPLICATIVE_OPERATORS,
                StandardCodeStyle.SPACE_AROUND_UNARY_OPERATOR,
                StandardCodeStyle.SPACE_AROUND_METHOD_REF_DBL_COLON,
                StandardCodeStyle.SPACE_BEFORE_CLASS_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_METHOD_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_IF_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_ELSE_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_FOR_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_WHILE_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_DO_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_SWITCH_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_TRY_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_CATCH_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_FINALLY_LBRACE,
                PowerShellCodeStyle.SPACE_BEFORE_DATA_LBRACE,
                PowerShellCodeStyle.SPACE_BEFORE_TRAP_LBRACE,
                StandardCodeStyle.SPACE_BEFORE_ELSE_KEYWORD,
                StandardCodeStyle.SPACE_BEFORE_WHILE_KEYWORD,
                StandardCodeStyle.SPACE_BEFORE_CATCH_KEYWORD,
                StandardCodeStyle.SPACE_BEFORE_FINALLY_KEYWORD,
                StandardCodeStyle.SPACE_WITHIN_BRACES,
                StandardCodeStyle.SPACE_WITHIN_BRACKETS,
                StandardCodeStyle.SPACE_WITHIN_PARENTHESES,
                PowerShellCodeStyle.SPACE_WITHIN_SUB_EXPRESSION_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_METHOD_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_EMPTY_METHOD_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_METHOD_CALL_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_EMPTY_METHOD_CALL_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_IF_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_FOR_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_WHILE_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_SWITCH_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_CAST_PARENTHESES,
                StandardCodeStyle.SPACE_WITHIN_ANNOTATION_PARENTHESES,
                StandardCodeStyle.SPACE_BEFORE_COMMA,
                StandardCodeStyle.SPACE_AFTER_COMMA,
                StandardCodeStyle.SPACE_BEFORE_SEMICOLON,
                StandardCodeStyle.SPACE_AFTER_SEMICOLON,
                StandardCodeStyle.SPACE_AFTER_TYPE_CAST,
                PowerShellCodeStyle.SPACE_BEFORE_COLON,
                PowerShellCodeStyle.SPACE_AFTER_COLON
            );
    }

    private static void describeWrapping(CodeStyleDescription description) {
        description.page(StandardCodeStylePages.WRAPPING)
            .add(
                StandardCodeStyle.RIGHT_MARGIN,
                StandardCodeStyle.VISUAL_GUIDES,
                StandardCodeStyle.WRAP_ON_TYPING,
                StandardCodeStyle.WRAP_LONG_LINES,
                StandardCodeStyle.KEEP_LINE_BREAKS,
                StandardCodeStyle.KEEP_FIRST_COLUMN_COMMENT,
                StandardCodeStyle.KEEP_SIMPLE_BLOCKS_IN_ONE_LINE,
                StandardCodeStyle.KEEP_SIMPLE_METHODS_IN_ONE_LINE,
                StandardCodeStyle.KEEP_SIMPLE_LAMBDAS_IN_ONE_LINE,
                StandardCodeStyle.KEEP_SIMPLE_CLASSES_IN_ONE_LINE,
                PowerShellCodeStyle.KEEP_SIMPLE_HASH_LITERAL_IN_ONE_LINE,
                StandardCodeStyle.CLASS_BRACE_STYLE,
                StandardCodeStyle.METHOD_BRACE_STYLE,
                StandardCodeStyle.BRACE_STYLE,
                StandardCodeStyle.METHOD_PARAMETERS_WRAP,
                StandardCodeStyle.ALIGN_MULTILINE_PARAMETERS,
                StandardCodeStyle.METHOD_PARAMETERS_LPAREN_ON_NEXT_LINE,
                StandardCodeStyle.METHOD_PARAMETERS_RPAREN_ON_NEXT_LINE,
                PowerShellCodeStyle.BLOCK_PARAMETER_CLAUSE_WRAP,
                PowerShellCodeStyle.ALIGN_MULTILINE_BLOCK_PARAMETERS,
                PowerShellCodeStyle.BLOCK_PARAMETERS_LPAREN_ON_NEXT_LINE,
                PowerShellCodeStyle.BLOCK_PARAMETERS_RPAREN_ON_NEXT_LINE,
                StandardCodeStyle.CALL_PARAMETERS_WRAP,
                StandardCodeStyle.ALIGN_MULTILINE_PARAMETERS_IN_CALLS,
                StandardCodeStyle.CALL_PARAMETERS_LPAREN_ON_NEXT_LINE,
                StandardCodeStyle.CALL_PARAMETERS_RPAREN_ON_NEXT_LINE,
                StandardCodeStyle.METHOD_CALL_CHAIN_WRAP,
                StandardCodeStyle.WRAP_FIRST_METHOD_IN_CALL_CHAIN,
                StandardCodeStyle.ALIGN_MULTILINE_CHAINED_METHODS,
                PowerShellCodeStyle.PIPELINE_TAIL_WRAP,
                PowerShellCodeStyle.ALIGN_MULTILINE_PIPELINE_STATEMENT,
                StandardCodeStyle.ELSE_ON_NEW_LINE,
                StandardCodeStyle.SPECIAL_ELSE_IF_TREATMENT,
                StandardCodeStyle.FOR_STATEMENT_WRAP,
                StandardCodeStyle.ALIGN_MULTILINE_FOR,
                StandardCodeStyle.FOR_STATEMENT_LPAREN_ON_NEXT_LINE,
                StandardCodeStyle.FOR_STATEMENT_RPAREN_ON_NEXT_LINE,
                StandardCodeStyle.WHILE_ON_NEW_LINE,
                StandardCodeStyle.CATCH_ON_NEW_LINE,
                StandardCodeStyle.FINALLY_ON_NEW_LINE,
                PowerShellCodeStyle.CATCH_TYPE_LIST_WRAP,
                PowerShellCodeStyle.ALIGN_MULTILINE_CATCH_TYPE_LIST,
                StandardCodeStyle.BINARY_OPERATION_WRAP,
                StandardCodeStyle.ALIGN_MULTILINE_BINARY_OPERATION,
                StandardCodeStyle.CLASS_ANNOTATION_WRAP,
                StandardCodeStyle.METHOD_ANNOTATION_WRAP,
                StandardCodeStyle.FIELD_ANNOTATION_WRAP,
                StandardCodeStyle.PARAMETER_ANNOTATION_WRAP,
                PowerShellCodeStyle.ATTRIBUTE_ARGUMENT_WRAP,
                PowerShellCodeStyle.ALIGN_MULTILINE_ATTRIBUTE_ARGUMENT
            );
    }
}
