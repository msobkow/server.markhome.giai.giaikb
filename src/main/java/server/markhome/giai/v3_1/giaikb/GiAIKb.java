/*
 *	server.markhome.giai.v1_1.ycf.v3_1.giaikb - Guided Intelligence Architecture Implementation v1.1 Driver Data Knowledge Base for Java JDK and TeaVM JavaScript environments
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation GiAI v1.1 Driver Data Knowledge Base for Java JDK and TeaVM JavaScript environments, as specified and
 *	agreed to under the terms of the Business Application Models processed by the Yorkton Code Fractal 2.13.42, 3.1.42, and later releases to produce the GiAI application schema source
 *	code.
 *
 *	LICENSE INFORMATION
 *
 *	Project GiAI 1.1 Driver Data Knowledge Base source components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later, or under a GiAI Ethical Commercial
 *	License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial Licenses, contact Mark
 *	Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The specific
 *	terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Driver Data Knowledge Base is an "ethical" project because all of the source code requires that users, developers, integrators, or distributors of
 *	any kind that rely on code from this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada,
 *	usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right
 *	to make political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens,
 *	but to anybody who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada
 *	rulings is that the GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the
 *	Canadian Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada
 *	or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.giaikb;

public class GiAIKb {
	public final static String LinkName = "GiAIKb";
	public final static String LinkVersion = "3.1.42";
	public final static String LibDescription =
		"	server.markhome.giai/server.markhome.giai.giaikb - Guided Intelligence Architecture Implementation v3.1 Driver Data Knowledge Base for Java JDK and TeaVM JavaScript environments\n"
	+	"\n"
	+	"	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)\n"
	+	"\n"
	+	"	These files are part of the Guided Intelligence Architecture Implementation GiAI v1.1 Driver Data Knowledge Base for Java JDK and TeaVM JavaScript environments, as specified and\n"
	+	"	agreed to under the terms of the Business Application Models processed by the Yorkton Code Fractal 2.13.42, 3.1.42, and later releases to produce the GiAI application schema source\n"
	+	"	code, Licensed under one of the GNU General Public License, Version 3.0 or later, or a Commercial License purchased from Mark Stephen Sobkow by contacting him at the above email\n"
	+	"	address and arranging to purchase a Commercial License allowing for modification and use of the Knowledge Base for customized internal applications whose source code is not\n"
	+	"	distributed to external organizations other than legal entities who are employed, contracted, hired, and used entirely internally to support and develop tools and products for\n"
	+	"	internal use by your software development team to produce your organization's application source code (a \"Development\" License); a Commercial License allowing for mutual\n"
	+	"	development and integration of software tools and products for general use by legally recognized entities in the public (a \"Deployment\" License); or a Commercial License allowing\n"
	+	"	for the potential transfer of your Licensed rights to other organizations, business entities, or organizational entities in the event of restructuring and rebranding (a \"Transferrable\"\n"
	+	"	License.)\n"
	+	"\n"
	+	"	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source code externally, allows\n"
	+	"	external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or you violate the terms of International Treaty Law as interpreted by\n"
	+	"	the International Criminal Court in the Hague, the North American Treaty Organization and other international organizations interested in the cooperative and peaceful progress of Humanity,\n"
	+	"	or violate the Laws of the Canadian Legal and Governmenental system as interpreted by the Canadian Courts.\n"
	+	"\n"
	+	"	In the event that you purchase a Commercial Distribution License, your License will be terminated if your organization violates User Consumer Protection Law as interpreted by the Nation \n"
	+	"	where the application is to be deployed or distributed, or the organization is rebranded, merged, or restructured, or you violate the terms of International Treaty Law as interpreted by\n"
	+	"	the International Criminal Court in the Hague, or violate the Laws of the Canadian Legal and Governmentental system as interpreted by the Canadian Courts.\n"
	+	"\n"
	+	"	In the event that you purchase a Transferrable License, your License is only terminated if your organization develops or produces illegal software tools and technologies according to the\n"
	+	"	Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application Source Code Development, Deployment, and Distribution with respect to fundamental Human Rights.\n"
	+	"\n"
	+	"	Any one of these Licenses comprises your organization's \"License\". You may not use this file nor derive variations of it except in compliance with the License or Commercial License\n"
	+	"	applicable to the .xml Driver Data Knowledge Base files unless you comply with the GNU General Public License 3.0 or later as indicated by the source code files included in this driver data\n"
	+	"	package.\n"
	+	"\n"
	+	"	Samples of the Commercial License permission grants are available at:\n"
	+	"\n"
	+	"		https://msobkow.github.io/mark-stephen-sobkows-licenses/\n"
	+	"\n"
	+	"	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are only examples of what\n"
	+	"	permissions the Commercial Licenses grant.\n"
	+	"\n"
	+	"	You may obtain a copy of the GNU General Public License 3.0 or later as applied to this packeage of driver data source files from:\n"
	+	"\n"
	+	"	    http://gnu.org/\n"
	+	"\n"
	+	"	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an \"AS IS\" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,\n"
	+	"	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian\n"
	+	"	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions\n"
	+	"	and limitations under the Licenses.\n"
	+	"\n"
	+	"	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license\n"
	+	"	at mark.sobkow@gmail.com\n"
	+	"\n"
	+	"	SPDX-License-Identifier: GPL-3.0\n";

	public static String getLinkName() {
		return( LinkName );
	}

	public static String getLinkVersion() {
		return( LinkVersion );
	}

	public static String getLibDescription() {
		return( LibDescription );
	}
}
